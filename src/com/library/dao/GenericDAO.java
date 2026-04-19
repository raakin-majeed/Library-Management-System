package com.library.dao;

import java.util.List;

/**
 * Generic DAO Interface
 * Demonstrates: Interface, Generics, Abstraction
 * @param <T> Entity type
 */
public interface GenericDAO<T> {
    
    /**
     * Create a new record
     * @param entity The entity to create
     * @return true if successful, false otherwise
     */
    boolean create(T entity);
    
    /**
     * Read/Retrieve a record by ID
     * @param id The ID of the record
     * @return The entity if found, null otherwise
     */
    T getById(int id);
    
    /**
     * Get all records
     * @return List of all entities
     */
    List<T> getAll();
    
    /**
     * Update an existing record
     * @param entity The entity with updated values
     * @return true if successful, false otherwise
     */
    boolean update(T entity);
    
    /**
     * Delete a record by ID
     * @param id The ID of the record to delete
     * @return true if successful, false otherwise
     */
    boolean delete(int id);
    
    /**
     * Search records based on a keyword
     * @param keyword The search keyword
     * @return List of matching entities
     */
    List<T> search(String keyword);
}
