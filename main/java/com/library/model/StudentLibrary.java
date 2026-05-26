package com.library.model;

public class StudentLibrary extends Library
{
    public void borrowBook()
    {
        System.out.println("Book Borrowed");
    }

    public void returnBook()
    {
        System.out.println("Book Returned");
    }
}