package com.example.randomquoteapp

import org.junit.Assert.*
import org.junit.Test

class QuoteListTest {

    private val quotes = QuoteRepository.quotes

    @Test
    fun quotesListIsNotEmpty() {
        assertTrue("Quote list should not be empty", quotes.isNotEmpty())
    }

    @Test
    fun quotesListHasVariety() {
        assertTrue("Quote list should contain more than one item", quotes.size > 1)
    }
}