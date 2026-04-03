import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

public class GameTest {
    private Game game;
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

    private void assertIllegalArgument(String guessNumber) {
        try{
            game.guess(guessNumber);
            Assertions.fail();
        }catch(IllegalArgumentException e){

        }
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
        game.question = "123" ;
        GuessResult result = game.guess("123");

        // JUnit5 + AssertJ
        assertThat(result).isNotNull();
        assertThat(result.isSolved()).isEqualTo(true);
        assertThat(result.getStrikes()).isEqualTo(3);
        assertThat(result.getBalls()).isEqualTo(0);
    }

    @Test
    void returnSolvedResultIfUnMatchedNumber(){
        game.question = "123" ;
        GuessResult result = game.guess("456");

        // JUnit5 + AssertJ
        assertThat(result).isNotNull();
        assertThat(result.isSolved()).isEqualTo(false);
        assertThat(result.getStrikes()).isEqualTo(0);
        assertThat(result.getBalls()).isEqualTo(0);
    }


}
