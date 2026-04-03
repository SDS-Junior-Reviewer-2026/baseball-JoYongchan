import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

public class GameTest {
    private Game game;
    private void assertIllegalArgument(String guessNumber) {
        try{
            game.guess(guessNumber);
            Assertions.fail();
        }catch(IllegalArgumentException e){

        }
    }

    private static void assertMatchedNumber(GuessResult result, boolean solved, int strikes, int balls) {
        assertThat(result).isNotNull();
        assertThat(result.isSolved()).isEqualTo(solved);
        assertThat(result.getStrikes()).isEqualTo(strikes);
        assertThat(result.getBalls()).isEqualTo(balls);
    }

    private void generationQuestion(String questionNumber){
        game.question = questionNumber;
    }

    @BeforeEach
    void setUp() {
        game = new Game();
    }


    @Test
    void createGame(){
        assertNotNull(game);
    }

    @Test
    void throwExceptionWhenInputIsNull(){
        assertIllegalArgument(null);
    }

    @Test
    void throwExceptionWhenInputLengthIsUnmatched(){
        assertIllegalArgument("12");
    }

    @Test
    void throwIllegalArgumentExceptionInvalidInput(){
        assertIllegalArgument(null);
        assertIllegalArgument("12");
        assertIllegalArgument("1234");
        assertIllegalArgument("12s");
        assertIllegalArgument("121");
    }

    @Test
    void returnSolvedResultIfMatchedNumber(){
        generationQuestion("123");
        assertMatchedNumber(game.guess("123"), true, 3, 0);
    }

    @Test
    void returnSolvedResultIfUnMatchedNumber(){
        generationQuestion("123");
        assertMatchedNumber(game.guess("456"), false, 0, 0);
    }

    @Test
    void returnUnSolvedResultIfSomeMatchedNumber(){
        generationQuestion("123");
        assertMatchedNumber(game.guess("120"), false, 2, 0);
        assertMatchedNumber(game.guess("061"), false, 0, 1);
        assertMatchedNumber(game.guess("136"), false, 1, 1);
    }
}
