package com.example.data.paging

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import com.example.data.dao.NewsDao
import com.example.data.entity.NewsEntity
import com.example.data.mapper.toEntity
import com.example.network.api.NewsApi
import com.example.network.utils.NetworkChecker
import retrofit2.HttpException
import java.io.IOException

@OptIn(ExperimentalPagingApi::class)
class NewsRemoteMediator(
    private val newsDao: NewsDao,
    private val newsApi: NewsApi,
    private val networkChecker: NetworkChecker,
    private val category: String? = null,
    private val searchQuery: String? = null
) : RemoteMediator<Int, NewsEntity>() {

    // Храним состояние пагинации
    private var nextPage: Int = 0
    private var isEndReached: Boolean = false

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, NewsEntity>
    ): MediatorResult {
        return when (loadType) {
            LoadType.REFRESH -> loadRefresh(state)
            LoadType.PREPEND -> {
                // Не поддерживаем загрузку вверх (начало списка)
                MediatorResult.Success(endOfPaginationReached = true)
            }
            LoadType.APPEND -> loadAppend(state)
        }
    }

    private suspend fun loadRefresh(state: PagingState<Int, NewsEntity>): MediatorResult {
        // Сбрасываем состояние при обновлении
        nextPage = 0
        isEndReached = false

        return try {
            if (!networkChecker.hasInternetConnection()) {
                return MediatorResult.Success(endOfPaginationReached = false)
            }

            // Загружаем первую страницу (page = 0)
            val response = when {
                searchQuery != null -> newsApi.searchNews(
                    query = searchQuery,
                    page = 0,
                    size = PAGE_SIZE
                )
                category != null -> newsApi.getNewsByCategory(
                    name = category,
                    page = 0,
                    size = PAGE_SIZE
                )
                else -> newsApi.getAllNews(
                    page = 0,
                    size = PAGE_SIZE,
                    sortBy = "publishedAt",
                    sortDirection = "DESC"
                )
            }

            if (!response.isSuccessful) {
                return MediatorResult.Error(HttpException(response))
            }

            val newsPage = response.body()
                ?: return MediatorResult.Success(endOfPaginationReached = true)

            val entities = newsPage.content.map { it.toEntity() }

            // Очищаем БД и сохраняем первую страницу
            updateNewsInDatabase(newEntities = entities)

            // Определяем, есть ли следующая страница
            isEndReached = newsPage.last || newsPage.content.isEmpty()
            nextPage = if (isEndReached) 0 else newsPage.page + 1

            MediatorResult.Success(endOfPaginationReached = isEndReached)
        } catch (e: IOException) {
            MediatorResult.Error(e)
        } catch (e: HttpException) {
            MediatorResult.Error(e)
        } catch (e: Exception) {
            MediatorResult.Error(e)
        }
    }

    private suspend fun updateNewsInDatabase(newEntities: List<NewsEntity>) {
        // Получаем существующие ID
        val existingIds = newsDao.getAllIds()

        // Разделяем на новые и существующие
        val toInsert = newEntities.filter { it.id !in existingIds }
        val toUpdate = newEntities.filter { it.id in existingIds }

        // Вставляем новые
        if (toInsert.isNotEmpty()) {
            newsDao.insertNews(toInsert)
        }

        // Обновляем существующие
        toUpdate.forEach { news ->
            newsDao.updateNews(news)
        }

        // Удаляем те, что больше не в ответе (если нужно)
        val newIds = newEntities.map { it.id }.toSet()
        val toDelete = existingIds.filter { it !in newIds }
        if (toDelete.isNotEmpty()) {
            newsDao.deleteNewsByIds(toDelete)
        }
    }

    private suspend fun loadAppend(state: PagingState<Int, NewsEntity>): MediatorResult {
        // Если конец уже достигнут — не загружаем
        if (isEndReached) {
            return MediatorResult.Success(endOfPaginationReached = true)
        }

        return try {
            if (!networkChecker.hasInternetConnection()) {
                return MediatorResult.Success(endOfPaginationReached = false)
            }

            // Загружаем следующую страницу
            val response = when {
                searchQuery != null -> newsApi.searchNews(
                    query = searchQuery,
                    page = nextPage,
                    size = PAGE_SIZE
                )
                category != null -> newsApi.getNewsByCategory(
                    name = category,
                    page = nextPage,
                    size = PAGE_SIZE
                )
                else -> newsApi.getAllNews(
                    page = nextPage,
                    size = PAGE_SIZE,
                    sortBy = "publishedAt",
                    sortDirection = "DESC"
                )
            }

            if (!response.isSuccessful) {
                return MediatorResult.Error(HttpException(response))
            }

            val newsPage = response.body()
                ?: return MediatorResult.Success(endOfPaginationReached = true)

            val entities = newsPage.content.map { it.toEntity() }

            // Добавляем новую страницу в БД
            if (entities.isNotEmpty()) {
                newsDao.insertNews(entities)
            }

            // Определяем, есть ли следующая страница
            isEndReached = newsPage.last || newsPage.content.isEmpty()
            nextPage = if (isEndReached) 0 else newsPage.page + 1

            MediatorResult.Success(endOfPaginationReached = isEndReached)
        } catch (e: IOException) {
            MediatorResult.Error(e)
        } catch (e: HttpException) {
            MediatorResult.Error(e)
        } catch (e: Exception) {
            MediatorResult.Error(e)
        }
    }

    override suspend fun initialize(): InitializeAction {
        return if (networkChecker.hasInternetConnection()) {
            InitializeAction.LAUNCH_INITIAL_REFRESH
        } else {
            InitializeAction.SKIP_INITIAL_REFRESH
        }
    }

    companion object {
        private const val PAGE_SIZE = 20
    }
}