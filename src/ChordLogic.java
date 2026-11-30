import java.util.Arrays;
import java.util.Locale;

/**
 * Defines the logic for naming the chord
 * using the distance from the bass note to create numbered scale degrees for each note
 *
 * @author jplichta@purdue.edu
 *
 * @version 1.0
 */
public class ChordLogic {
    //provides a method to turn notes into numbers to compare to the bass note
    public int noteToNumber(String note) {
        return switch (note.toLowerCase()) {
            case "c" -> 1;
            case "c#", "db" -> 2;
            case "d" -> 3;
            case "d#", "eb" -> 4;
            case "e" -> 5;
            case "f" -> 6;
            case "f#", "gb" -> 7;
            case "g" -> 8;
            case "g#", "ab" -> 9;
            case "a" -> 10;
            case "a#", "bb" -> 11;
            case "b" -> 12;
            default -> throw new IllegalArgumentException("Not a note: " + note);
        };
    }

    public int[] makeIntervalArray(String[] chordNotes, String bassNote) {
        int [] intervalArray = new int[chordNotes.length];
        int rootNumber = noteToNumber(bassNote);

        for (int i = 0; i < chordNotes.length; i++) {
            int noteNumber = noteToNumber(chordNotes[i]);
            intervalArray[i] = Math.floorMod(noteNumber - rootNumber, 12);

        }
        java.util.Arrays.sort(intervalArray);
        return intervalArray;
    }
    //getBassDegree returns the degree within the key that the bass lies
    public int getBassDegree(String bassNote, String key) {
        int bassDegree = 0;
        switch (key.toLowerCase()) {
            case ("c") -> {
                switch (bassNote.toLowerCase()) {
                    case "c" -> {
                        bassDegree = 1;
                    }
                    case "c#", "db" -> {
                        bassDegree = 2;
                    }
                    case "d" -> {
                        bassDegree = 3;
                    }
                    case "d#", "eb" -> {
                        bassDegree = 4;
                    }
                    case "e" -> {
                        bassDegree = 5;
                    }
                    case "f" -> {
                        bassDegree = 6;
                    }
                    case "f#", "gb" -> {
                        bassDegree = 7;
                    }
                    case "g" -> {
                        bassDegree = 8;
                    }
                    case "g#", "ab" -> {
                        bassDegree = 9;
                    }
                    case "a" -> {
                        bassDegree = 10;
                    }
                    case "a#", "bb" -> {
                        bassDegree = 11;
                    }
                    case "b" -> {
                        bassDegree = 12;
                    }
                }
            }
            case "c#", "db" -> {
                switch (bassNote.toLowerCase()) {
                    case "c" -> {
                        bassDegree = 12;
                    }
                    case "c#", "db" -> {
                        bassDegree = 1;
                    }
                    case "d" -> {
                        bassDegree = 2;
                    }
                    case "d#", "eb" -> {
                        bassDegree = 3;
                    }
                    case "e" -> {
                        bassDegree = 4;
                    }
                    case "f" -> {
                        bassDegree = 5;
                    }
                    case "f#", "gb" -> {
                        bassDegree = 6;
                    }
                    case "g" -> {
                        bassDegree = 7;
                    }
                    case "g#", "ab" -> {
                        bassDegree = 8;
                    }
                    case "a" -> {
                        bassDegree = 9;
                    }
                    case "a#", "bb" -> {
                        bassDegree = 10;
                    }
                    case "b" -> {
                        bassDegree = 11;
                    }
                }
            }
            case "d" -> {
                switch (bassNote.toLowerCase()) {
                    case "c" -> {
                        bassDegree = 11;
                    }
                    case "c#", "db" -> {
                        bassDegree = 12;
                    }
                    case "d" -> {
                        bassDegree = 1;
                    }
                    case "d#", "eb" -> {
                        bassDegree = 2;
                    }
                    case "e" -> {
                        bassDegree = 3;
                    }
                    case "f" -> {
                        bassDegree = 4;
                    }
                    case "f#", "gb" -> {
                        bassDegree = 5;
                    }
                    case "g" -> {
                        bassDegree = 6;
                    }
                    case "g#", "ab" -> {
                        bassDegree = 7;
                    }
                    case "a" -> {
                        bassDegree = 8;
                    }
                    case "a#", "bb" -> {
                        bassDegree = 9;
                    }
                    case "b" -> {
                        bassDegree = 10;
                    }
                }
            }
            case "d#", "eb" -> {
                switch (bassNote.toLowerCase()) {
                    case "c" -> {
                        bassDegree = 10;
                    }
                    case "c#", "db" -> {
                        bassDegree = 11;
                    }
                    case "d" -> {
                        bassDegree = 12;
                    }
                    case "d#", "eb" -> {
                        bassDegree = 1;
                    }
                    case "e" -> {
                        bassDegree = 2;
                    }
                    case "f" -> {
                        bassDegree = 3;
                    }
                    case "f#", "gb" -> {
                        bassDegree = 4;
                    }
                    case "g" -> {
                        bassDegree = 5;
                    }
                    case "g#", "ab" -> {
                        bassDegree = 6;
                    }
                    case "a" -> {
                        bassDegree = 7;
                    }
                    case "a#", "bb" -> {
                        bassDegree = 8;
                    }
                    case "b" -> {
                        bassDegree = 9;
                    }
                }
            }
            case "e" -> {
                switch (bassNote.toLowerCase()) {
                    case "c" -> {
                        bassDegree = 9;
                    }
                    case "c#", "db" -> {
                        bassDegree = 10;
                    }
                    case "d" -> {
                        bassDegree = 11;
                    }
                    case "d#", "eb" -> {
                        bassDegree = 12;
                    }
                    case "e" -> {
                        bassDegree = 1;
                    }
                    case "f" -> {
                        bassDegree = 2;
                    }
                    case "f#", "gb" -> {
                        bassDegree = 3;
                    }
                    case "g" -> {
                        bassDegree = 4;
                    }
                    case "g#", "ab" -> {
                        bassDegree = 5;
                    }
                    case "a" -> {
                        bassDegree = 6;
                    }
                    case "a#", "bb" -> {
                        bassDegree = 7;
                    }
                    case "b" -> {
                        bassDegree = 8;
                    }
                }
            }
            case "f" -> {
                switch (bassNote.toLowerCase()) {
                    case "c" -> {
                        bassDegree = 8;
                    }
                    case "c#", "db" -> {
                        bassDegree = 9;
                    }
                    case "d" -> {
                        bassDegree = 10;
                    }
                    case "d#", "eb" -> {
                        bassDegree = 11;
                    }
                    case "e" -> {
                        bassDegree = 12;
                    }
                    case "f" -> {
                        bassDegree = 1;
                    }
                    case "f#", "gb" -> {
                        bassDegree = 2;
                    }
                    case "g" -> {
                        bassDegree = 3;
                    }
                    case "g#", "ab" -> {
                        bassDegree = 4;
                    }
                    case "a" -> {
                        bassDegree = 5;
                    }
                    case "a#", "bb" -> {
                        bassDegree = 6;
                    }
                    case "b" -> {
                        bassDegree = 7;
                    }
                }
            }
            case "f#", "gb" -> {
                switch (bassNote.toLowerCase()) {
                    case "c" -> {
                        bassDegree = 7;
                    }
                    case "c#", "db" -> {
                        bassDegree = 8;
                    }
                    case "d" -> {
                        bassDegree = 9;
                    }
                    case "d#", "eb" -> {
                        bassDegree = 10;
                    }
                    case "e" -> {
                        bassDegree = 11;
                    }
                    case "f" -> {
                        bassDegree = 12;
                    }
                    case "f#", "gb" -> {
                        bassDegree = 1;
                    }
                    case "g" -> {
                        bassDegree = 2;
                    }
                    case "g#", "ab" -> {
                        bassDegree = 3;
                    }
                    case "a" -> {
                        bassDegree = 4;
                    }
                    case "a#", "bb" -> {
                        bassDegree = 5;
                    }
                    case "b" -> {
                        bassDegree = 6;
                    }
                }
            }
            case "g" -> {
                switch (bassNote.toLowerCase()) {
                    case "c" -> {
                        bassDegree = 6;
                    }
                    case "c#", "db" -> {
                        bassDegree = 7;
                    }
                    case "d" -> {
                        bassDegree = 8;
                    }
                    case "d#", "eb" -> {
                        bassDegree = 9;
                    }
                    case "e" -> {
                        bassDegree = 10;
                    }
                    case "f" -> {
                        bassDegree = 11;
                    }
                    case "f#", "gb" -> {
                        bassDegree = 12;
                    }
                    case "g" -> {
                        bassDegree = 1;
                    }
                    case "g#", "ab" -> {
                        bassDegree = 2;
                    }
                    case "a" -> {
                        bassDegree = 3;
                    }
                    case "a#", "bb" -> {
                        bassDegree = 4;
                    }
                    case "b" -> {
                        bassDegree = 5;
                    }
                }
            }
            case "g#", "ab" -> {
                switch (bassNote.toLowerCase()) {
                    case "c" -> {
                        bassDegree = 5;
                    }
                    case "c#", "db" -> {
                        bassDegree = 6;
                    }
                    case "d" -> {
                        bassDegree = 7;
                    }
                    case "d#", "eb" -> {
                        bassDegree = 8;
                    }
                    case "e" -> {
                        bassDegree = 9;
                    }
                    case "f" -> {
                        bassDegree = 10;
                    }
                    case "f#", "gb" -> {
                        bassDegree = 11;
                    }
                    case "g" -> {
                        bassDegree = 12;
                    }
                    case "g#", "ab" -> {
                        bassDegree = 1;
                    }
                    case "a" -> {
                        bassDegree = 2;
                    }
                    case "a#", "bb" -> {
                        bassDegree = 3;
                    }
                    case "b" -> {
                        bassDegree = 4;
                    }
                }
            }
            case "a" -> {
                switch (bassNote.toLowerCase()) {
                    case "c" -> {
                        bassDegree = 4;
                    }
                    case "c#", "db" -> {
                        bassDegree = 5;
                    }
                    case "d" -> {
                        bassDegree = 6;
                    }
                    case "d#", "eb" -> {
                        bassDegree = 7;
                    }
                    case "e" -> {
                        bassDegree = 8;
                    }
                    case "f" -> {
                        bassDegree = 9;
                    }
                    case "f#", "gb" -> {
                        bassDegree = 10;
                    }
                    case "g" -> {
                        bassDegree = 11;
                    }
                    case "g#", "ab" -> {
                        bassDegree = 12;
                    }
                    case "a" -> {
                        bassDegree = 1;
                    }
                    case "a#", "bb" -> {
                        bassDegree = 2;
                    }
                    case "b" -> {
                        bassDegree = 3;
                    }
                }
            }
            case "a#", "bb" -> {
                switch (bassNote.toLowerCase()) {
                    case "c" -> {
                        bassDegree = 3;
                    }
                    case "c#", "db" -> {
                        bassDegree = 4;
                    }
                    case "d" -> {
                        bassDegree = 5;
                    }
                    case "d#", "eb" -> {
                        bassDegree = 6;
                    }
                    case "e" -> {
                        bassDegree = 7;
                    }
                    case "f" -> {
                        bassDegree = 8;
                    }
                    case "f#", "gb" -> {
                        bassDegree = 9;
                    }
                    case "g" -> {
                        bassDegree = 10;
                    }
                    case "g#", "ab" -> {
                        bassDegree = 11;
                    }
                    case "a" -> {
                        bassDegree = 12;
                    }
                    case "a#", "bb" -> {
                        bassDegree = 1;
                    }
                    case "b" -> {
                        bassDegree = 2;
                    }
                }
            }
            case "b" -> {
                switch (bassNote.toLowerCase()) {
                    case "c" -> {
                        bassDegree = 2;
                    }
                    case "c#", "db" -> {
                        bassDegree = 3;
                    }
                    case "d" -> {
                        bassDegree = 4;
                    }
                    case "d#", "eb" -> {
                        bassDegree = 5;
                    }
                    case "e" -> {
                        bassDegree = 6;
                    }
                    case "f" -> {
                        bassDegree = 7;
                    }
                    case "f#", "gb" -> {
                        bassDegree = 8;
                    }
                    case "g" -> {
                        bassDegree = 9;
                    }
                    case "g#", "ab" -> {
                        bassDegree = 10;
                    }
                    case "a" -> {
                        bassDegree = 11;
                    }
                    case "a#", "bb" -> {
                        bassDegree = 12;
                    }
                    case "b" -> {
                        bassDegree = 1;
                    }
                }
            }
        }
        return bassDegree;
    }
    //returns the named chord using an array of intervals matching chord qualities
    public String getChordName(String[] chordNotes, String bassNote) {
        String chordName = "";
        String seven = "7";
        String minor = "m";
        String slash = "/";
        String major = "maj";

        int bassNumber = noteToNumber(bassNote);

        //specific checks for major, minor, and dom 9 chords, since their
        //roots will not be within the notes.

        int[] bassIntervals = makeIntervalArray(chordNotes, bassNote);
        if (Arrays.equals(bassIntervals, new int[]{2, 4, 7, 11})) {
            return bassNote.toUpperCase(Locale.ROOT) + "maj9";
        }
        if (Arrays.equals(bassIntervals, new int[]{2, 3, 7, 10})) {
            return bassNote.toUpperCase(Locale.ROOT) + "min9";
        }
        if (Arrays.equals(bassIntervals, new int[]{2, 4, 7, 10})) {
            return bassNote.toUpperCase(Locale.ROOT) + "9";
        }

        /** tries to put the root as all four chord notes to see if it'll
        line up into the given interval pattern. if so, set the chord name
        and check if the working root is also the bass note. if not,
        it is a slash chord. */

        for (String root : chordNotes) {

                int[] intervals = makeIntervalArray(chordNotes, root);

                if (Arrays.equals(intervals, new int[]{0, 4, 7, 10})) {
                    chordName = root.toUpperCase(Locale.ROOT) + seven;

                    if (noteToNumber(root) != bassNumber) {
                        chordName += slash + bassNote.toUpperCase(Locale.ROOT);
                    }

                }
                if (Arrays.equals(intervals, new int[]{0, 3, 7, 10})) {
                    chordName = root.toUpperCase(Locale.ROOT) + minor + seven;
                    if (noteToNumber(root) != bassNumber) {
                        chordName += slash + bassNote.toUpperCase(Locale.ROOT);
                    }
                }
                if (Arrays.equals(intervals, new int[]{0, 4, 7, 11})) {
                    chordName = root.toUpperCase(Locale.ROOT) + major + seven;
                    if (noteToNumber(root) != bassNumber) {
                        chordName += slash + bassNote.toUpperCase(Locale.ROOT);
                    }
                }
                if (Arrays.equals(intervals, new int[]{2, 4, 7, 11})) {

                    if (noteToNumber(root) != bassNumber) {
                        chordName = root.toUpperCase(Locale.ROOT) + major + "9";
                    }
                }
            }

        int[] intervals = makeIntervalArray(chordNotes, bassNote);

        return chordName;
    }
    public String bassDegreeToRoman(String bassNote, String key) {
        return switch (getBassDegree(bassNote, key)) {
            case 1 -> "I";
            case 2 -> "bii";
            case 3 -> "ii";
            case 4 -> "biii";
            case 5 -> "iii";
            case 6 -> "IV";
            case 7 -> "bV";
            case 8 -> "V";
            case 9 -> "bvi";
            case 10 -> "vi";
            case 11 -> "bvii°";
            case 12 -> "vii°";
            default -> throw new IllegalArgumentException();
        };
    }
    public String getRelativeChordName(String[] chordNotes, String bassNote, String key) {
        String relativeChordName = "";
        String chordName = getChordName(chordNotes, bassNote);
        if (chordName.isEmpty()) {
            return "";
        }

        int rootLength = 1;
        if (chordName.length() > 1) {
            char secondChar = chordName.charAt(1);
            if (secondChar == '#' || secondChar == 'B' || secondChar == 'b') {
                rootLength = 2;
            }
        }

        String root = chordName.substring(0, rootLength);
        relativeChordName = bassDegreeToRoman(root, key) + chordName.substring(1);
        return relativeChordName;
    }
}
