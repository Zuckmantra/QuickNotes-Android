package com.example.miprimeraappsena.data

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class NoteRepository @Inject constructor(private val noteDao: NoteDao) {
    fun getAllNotes(): Flow<List<NoteEntity>> = noteDao.getAllNotes()
    suspend fun getNoteById(id: Int) = noteDao.getNoteById(id)
    suspend fun saveNote(note: NoteEntity) = noteDao.upsertNote(note)
    suspend fun deleteNote(note: NoteEntity) = noteDao.deleteNote(note)
}
