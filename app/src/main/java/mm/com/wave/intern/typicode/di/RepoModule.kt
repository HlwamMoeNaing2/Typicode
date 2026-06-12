package mm.com.wave.intern.typicode.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import mm.com.wave.intern.typicode.repo.PostRepository
import mm.com.wave.intern.typicode.repo.PostRepositoryImpl
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object RepoModule {

    @Provides
    @Singleton
    fun provideWalletUserRepo(impl: PostRepositoryImpl): PostRepository = impl

}