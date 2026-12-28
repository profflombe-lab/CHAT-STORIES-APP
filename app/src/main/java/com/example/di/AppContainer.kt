package com.example.di

import android.content.Context
import com.example.data.local.BetweenUsDatabase
import com.example.data.local.UserPreferencesRepository
import com.example.data.repository.ConversationRepository

class AppContainer(context: Context) {
    private val database: BetweenUsDatabase = BetweenUsDatabase.getInstance(context)
    private val prefsRepository: UserPreferencesRepository = UserPreferencesRepository(context)
    val conversationRepository: ConversationRepository = ConversationRepository(
        dao = database.conversationDao(),
        prefsRepo = prefsRepository
    )
}
