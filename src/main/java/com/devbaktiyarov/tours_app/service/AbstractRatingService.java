package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.entity.User;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

public abstract class AbstractRatingService<T, R> {

    protected abstract Optional<R> findRatingByUserAndEntity(Long userId, Long entityId);

    protected abstract R createNewRating(User user, T entity, int rating, String comment);

    protected abstract void saveRating(R rating);

    protected abstract T findEntityById(Long entityId);

    protected abstract double getAverageRating(T entity);

    protected abstract int getRatingCount(T entity);

    protected abstract void setAverageRating(T entity, double average);

    protected abstract void setRatingCount(T entity, int count);

    protected abstract void saveEntity(T entity);

    protected abstract User findUserById(Long userId);

    protected abstract int getRatingValue(R rating);

    protected abstract void updateRating(R rating, int newValue, String newComment);

    protected abstract List<R> getRatings();
    
    @Transactional
    public void addOrUpdateRating(Long userId, Long entityId, int rating, String comment) {
        User user = findUserById(userId);
        T entity = findEntityById(entityId);

        Optional<R> existingRatingOpt = findRatingByUserAndEntity(userId, entityId);

        if (existingRatingOpt.isPresent()) {
            R existingRating = existingRatingOpt.get();
            int oldRatingValue = getRatingValue(existingRating);

            updateRating(existingRating, rating, comment);
            saveRating(existingRating);

            double totalSum = getAverageRating(entity) * getRatingCount(entity);
            totalSum = totalSum - oldRatingValue + rating;
            setAverageRating(entity, totalSum / getRatingCount(entity));

        } else {
            R newRating = createNewRating(user, entity, rating, comment);
            saveRating(newRating);

            int newCount = getRatingCount(entity) + 1;
            double totalSum = getAverageRating(entity) * getRatingCount(entity) + rating;
            setRatingCount(entity, newCount);
            setAverageRating(entity, totalSum / newCount);
        }
        saveEntity(entity);
    }

}