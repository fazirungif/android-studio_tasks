package com.example.notes

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.switchMap
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class NotesViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getInstance(application).noteDao()
    private val _query = MutableLiveData("")
    private val _oldFirst = MutableLiveData(false)

    val notes: LiveData<List<Note>> = _query.switchMap { q ->
        _oldFirst.switchMap { oldFirst ->
            when {
                q.isBlank() && !oldFirst -> dao.getAll().asLiveData()
                q.isBlank() -> dao.getAllOldFirst().asLiveData()
                !oldFirst -> dao.search(q).asLiveData()
                else -> dao.searchOldFirst(q).asLiveData()
            }
        }
    }

    fun setSearch(query: String) {
        _query.value = query
    }

    fun setOldFirst(value: Boolean) {
        _oldFirst.value = value
    }

    fun add(text: String) {
        viewModelScope.launch {
            dao.insert(Note(text = text, createdAt = System.currentTimeMillis()))
        }
    }

    fun delete(note: Note) {
        viewModelScope.launch {
            dao.delete(note)
        }
    }
}