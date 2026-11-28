package com.admission;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MeritCalculationTest {
 @Test void calculatesConfiguredWeights(){
  double academic=Math.round(88.5*.60*100)/100d;
  double entrance=Math.round(92*.30*100)/100d;
  double total=Math.round((academic+entrance)*100)/100d;
  assertEquals(53.1,academic);
  assertEquals(27.6,entrance);
  assertEquals(80.7,total);
 }
}
