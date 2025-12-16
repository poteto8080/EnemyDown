package plugin_enemydown.data;


import lombok.Getter;
import lombok.Setter;

/**
 * EnemyDownのゲームを実行する際のスコア情報を扱うオブジェクト
 */


@Getter
@Setter
public class PlayerScore {
  private String playerName;
  private int score;

}
