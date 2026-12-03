/* Copyright (c) 2026. Smart Payment Technologies Limited. All Rights Reserved.
 *
 * This software is the confidential and proprietary information of Smart
 * Payment Technologies Limited. ("Confidential Information"). You shall not
 * disclose such Confidential Information and shall use it only in accordance
 * with the terms of the license agreement you entered into with Smart Payment
 * Technologies Limited.
 *
 * SMART PAYMENT TECHNOLOGIES LIMITED MAKES NO REPRESENTATIONS OR WARRANTIES
 * ABOUT THE SUITABILITY OF THE SOFTWARE, EITHER EXPRESS OR IMPLIED, INCLUDING
 * BUT NOT LIMITED TO THE IMPLIED WARRANTIES OF MERCHANTABILITY, FITNESS FOR A
 * PARTICULAR PURPOSE, OR NON-INFRINGEMENT. SMART PAYMENT TECHNOLOGIES LIMITED
 * SHALL NOT BE LIABLE FOR ANY DAMAGES SUFFERED BY LICENSEE AS A RESULT OF
 * USING, MODIFYING OR DISTRIBUTING THIS SOFTWARE OR ITS DERIVATIVES. */

package com.example.practice.adventcode;

public class DayTwo {
  public static void main(String[] args) {
    // System.out.println(Maze.applyProgramUsingFurtherest("roygbvroygbvroygbv"));
    // System.out.println(Maze.applyProgramUsingFurtherest("boborroboovbrvbyyvorbbbboyoobrvrovyrrvyryoyrbooyyyvbyyorvyboyovroyvoroyyoyrvbbyyvooybyrvbobrbobvbyrbbbyyyoovyrbryoyrrovbbvybbyobryovybovryobryoyryyyyyvyyyvrbbyyobvyoyvyyyvyybbrrryybrvvbyyrrrybvbybobyyryybyyyorvryobrbryvrorrovvbrorooyrroybyrbobbyrbrbbyybvobyrybyobbbryyorbyobbbbbbvorrbrrrvryvybrybbrrbbrrryoyryorrrbrvrrybrbyorrooborrryobryvybryyroyoybyyoboboryryobvyroybyvyyorryroyyyyyrobryoyvyoovroryoooyyrooobbvyrvyyborbyyyorrorbobbovbroyyyryvbryboyoyyyoovrbrrvbyyrorvrbyyyvoyybryoybbrovyryyvobybryovyrrryyvrrbryyybbyyrroyvroboybyryboyyoryyrbyvbrvbybryboryvybvyyvooyrryyyvvyrbyoyrbyobryvbyoybvbbyrrrybovbbrybrrvybvbvorrooborbbobyrryvyvbbyyvbrbrboyrovbyyrbbryobroyyyobrvyvvyovyryrbrovvyyoyybyooryvobborbvoybyybyoyovrbyryyrrobybbyooryvoyyooyoryryoyoryyyyyrrobyvyoyyorvrobyyrvyoyooyyyrvobyyvrbbovvoyrboybbyyyyrryyorobyyrbrrbbbrrbbvybovrooyryvyoryoybryvryyboovryorobrrvyboyrovbobyyrvrobryvbyryybooorryvybvybvobyrbryrryyrby"));
    System.out.println(Maze.applyProgram("boborroboovbrvbyyvorbbbboyoobrvrovyrrvyryoyrbooyyyvbyyorvyboyovroyvoroyyoyrvbbyyvooybyrvbobrbobvbyrbbbyyyoovyrbryoyrrovbbvybbyobryovybovryobryoyryyyyyvyyyvrbbyyobvyoyvyyyvyybbrrryybrvvbyyrrrybvbybobyyryybyyyorvryobrbryvrorrovvbrorooyrroybyrbobbyrbrbbyybvobyrybyobbbryyorbyobbbbbbvorrbrrrvryvybrybbrrbbrrryoyryorrrbrvrrybrbyorrooborrryobryvybryyroyoybyyoboboryryobvyroybyvyyorryroyyyyyrobryoyvyoovroryoooyyrooobbvyrvyyborbyyyorrorbobbovbroyyyryvbryboyoyyyoovrbrrvbyyrorvrbyyyvoyybryoybbrovyryyvobybryovyrrryyvrrbryyybbyyrroyvroboybyryboyyoryyrbyvbrvbybryboryvybvyyvooyrryyyvvyrbyoyrbyobryvbyoybvbbyrrrybovbbrybrrvybvbvorrooborbbobyrryvyvbbyyvbrbrboyrovbyyrbbryobroyyyobrvyvvyovyryrbrovvyyoyybyooryvobborbvoybyybyoyovrbyryyrrobybbyooryvoyyooyoryryoyoryyyyyrrobyvyoyyorvrobyyrvyoyooyyyrvobyyvrbbovvoyrboybbyyyyrryyorobyyrbrrbbbrrbbvybovrooyryvyoryoybryvryyboovryorobrrvyboyrovbobyyrvrobryvbyryybooorryvybvybvobyrbryrryyrby"));
    // System.out.println(Maze.applyProgram("obbvb"));
  }

  private class Maze {
    private final static String PATTERN = "roygbv";
    private final static String REVERSE_PATTERN = "rvbgyo";

    private static int currentIndex = 0;

    private static int moveToNextChar(char c) {
      for (int i = 1; i <= PATTERN.length(); i++) {
        int index = (i + currentIndex) % PATTERN.length();
        if (PATTERN.charAt(index) == c) {
          currentIndex = index;
          return i;
        }
      }
      return 0;
    }

    private static int applyProgram(String program) {
      int distance = 0;
      for (int i = 0; i < program.length(); i++) {
        distance += moveToNextChar(program.charAt(i));
      }
      return distance;
    }

    private static int applyProgramUsingFurtherest(String program) {
      String sortedProgram = sortByPattern(program, REVERSE_PATTERN);
      int distance = 0;
      for (int i = 0; i < sortedProgram.length(); i++) {
        distance += moveToNextChar(sortedProgram.charAt(i));
      }
      return distance;
    }

    private static String sortByPattern(String s, String pattern) {
      int[] counts = new int[pattern.length()];
      for (char c : s.toCharArray()) {
        counts[pattern.indexOf(c)]++;
      }
      StringBuilder sb = new StringBuilder();
      for (int i = 0; i < pattern.length(); i++) {
        sb.append(String.valueOf(pattern.charAt(i)).repeat(counts[i]));
      }
      return sb.toString();
    }
  }
}
