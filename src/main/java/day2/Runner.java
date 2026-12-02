package day2;

import java.util.HashMap;
import java.util.Map;

public class Runner {

    private static final String INPUT = "ryvgrvvyoovvoyygyrvogorovroogoyoryyyrgvovrvoyovgovovorygvggooogrryvygrvggrgroyvvgvoyororooyroorroygvvrrryyyvgvvooyvvyvgrgogoorrvvgvyvooyvgrvovoygrryroovoogvrgyyogrryyyoovvoyyyyyvyovvooyvvoyggyoooryyryoyoyryygrovoovrooyrgogorovvrovgrvyoorvoyyovyoyroorrrvgvogyyoovoovgryrgoogovrgvoyvvoorvoovvrgyroogrovoyooyvrvgryorgyoogyvgrryggrggrvovovvroygovgyvororvgrgyroorvgvyrgvoorryroyoygovovygoorryyoooggoooyoygvgvrgooovoyovoryvrorrorgygyrgogyrgggyyooovvygoyogvvoogrgoorrovvovovggvroyrvgvvvooyvovrooyroorvyyyyoygoyooogyogvvoygyrvrrroyrvoooooryovvyryovoyvgvrroooyvvvgyrgoooyooogrrorvroyyvroyvogvyvyorovooyroyrogoooryryyrrogogrgorrgrovyoyovvvvygovovovvrogggvvovrogoyvvorooyyryvoyvvrgooyvvvygrvrggvrorogvvovoorvyyvoogrgoroorvoorgvyryorvgggvyyogogyooovgrvvoovyyrrryryyroovyryvryovrgrorvrvvogoovoryoyoyrvvoorgyogvvvgogyrrvgrrvoogyrgggorvoorovrvyovyroroyoygyoyroyovyyvogoyygryvorgroyyygryvryrgrygvggvggryyyoovvyovyyygyorvvyyyorvgrrvrvyrvooooryooooogogvyrgvvggyrogovorryvvoyoorrvryyyrooroooogrogryvvvgggr";

    static void main() {
        Map<Character, Map<Character, Integer>> graph = new HashMap<>();
        graph.put('r', Map.of(
                'o', 1,
                'y', 2,
                'g', 3,
                'b', 4,
                'v', 5,
                'r', 6
        ));

        graph.put('o', Map.of(
                'y', 1,
                'g', 2,
                'b', 3,
                'v', 4,
                'r', 5,
                'o', 6
        ));

        graph.put('y', Map.of(
                'g', 1,
                'b', 2,
                'v', 3,
                'r', 4,
                'o', 5,
                'y', 6
        ));

        graph.put('g', Map.of(
                'b', 1,
                'v', 2,
                'r', 3,
                'o', 4,
                'y', 5,
                'g', 6
        ));

        graph.put('b', Map.of(
                'v', 1,
                'r', 2,
                'o', 3,
                'y', 4,
                'g', 5,
                'b', 6
        ));

        graph.put('v', Map.of(
                'r', 1,
                'o', 2,
                'y', 3,
                'g', 4,
                'b', 5,
                'v', 6
        ));

        Puzzle1 puzzle1 = new Puzzle1();
        System.out.println(puzzle1.solve(graph, INPUT));


        Puzzle2 puzzle2 = new Puzzle2();
        System.out.println(puzzle2.solve(graph, INPUT));
    }
}
