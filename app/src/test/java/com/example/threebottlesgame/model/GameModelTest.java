package com.example.threebottlesgame.model;

import org.junit.Test;

import java.util.Random;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class GameModelTest {
    @Test
    public void randomBallPositionStaysBetweenOneAndThree() {
        GameModel model = new GameModel(new Random(7));
        for (int i = 0; i < 100; i++) {
            int position = model.getBallBottle();
            assertTrue(position >= 1 && position <= GameModel.BOTTLE_COUNT);
            model.replay();
        }
    }

    @Test
    public void correctChoiceIncrementsScoreAndCorrectAnswers() {
        GameModel model = new GameModel(new FixedRandom(1));
        GameResult result = model.chooseBottle(2);
        assertTrue(result.isCorrect());
        assertEquals(1, model.getScore());
        assertEquals(1, model.getCorrectAnswers());
    }

    @Test
    public void wrongChoiceDoesNotIncrementScoreAndRevealsPosition() {
        GameModel model = new GameModel(new FixedRandom(1));
        GameResult result = model.chooseBottle(1);
        assertFalse(result.isCorrect());
        assertEquals(2, result.getBallBottle());
        assertEquals(0, model.getScore());
    }

    @Test
    public void onlyOneAttemptIsAcceptedPerRound() {
        GameModel model = new GameModel(new FixedRandom(0));
        model.chooseBottle(1);
        assertNull(model.chooseBottle(2));
        assertEquals(1, model.getAttempts());
    }

    @Test
    public void replayKeepsStatisticsAndNewGameResetsThem() {
        GameModel model = new GameModel(new FixedRandom(0));
        model.chooseBottle(1);
        model.replay();
        assertEquals(1, model.getScore());
        assertEquals(1, model.getAttempts());
        model.startNewGame();
        assertEquals(0, model.getScore());
        assertEquals(0, model.getAttempts());
        assertEquals(0, model.getCorrectAnswers());
        assertEquals(GameState.READY, model.getState());
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsBottleNumbersOutsideGame() {
        new GameModel(new FixedRandom(0)).chooseBottle(4);
    }

    private static final class FixedRandom extends Random {
        private final int value;

        private FixedRandom(int value) {
            this.value = value;
        }

        @Override
        public int nextInt(int bound) {
            return value;
        }
    }
}
