package com.example.newtictactoe5;

public class GameModule {
    //public static int xwin=0;
    //public static int owin=1;

    public int isWin(Cell [][] arr)
    {
        // 0=x win
        // 1=o win
        // 2 = no win
        int n = 5;             // מספר השורות/עמודות בלוח (5x5)
        int winLength = 4;     // כמה רצופים צריך בשביל לנצח

        // --- בדיקה לפי שורות ---
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= n - winLength; j++) {    // לולאה על כל "חלון" של 4 רצופים בשורה
                int v = arr[i][j].getval();
                if (v != 2) {
                    boolean ok = true;
                    for (int k = 1; k < winLength; k++) {
                        if (arr[i][j + k].getval() != v) {
                            ok = false;
                        }
                    }
                    if (ok) return v;
                }
            }
        }

        // --- בדיקה לפי טורים ---
        for (int j = 0; j < n; j++) {
            for (int i = 0; i <= n - winLength; i++) {
                int v = arr[i][j].getval();
                if (v != 2) {
                    boolean ok = true;
                    for (int k = 1; k < winLength; k++) {
                        if (arr[i + k][j].getval() != v) {
                            ok = false;
                        }
                    }
                    if (ok) return v;
                }
            }
        }

        // --- בדיקה לפי אלכסונים ראשיים (↘) ---
        for (int i = 0; i <= n - winLength; i++) {        // עובר על שורות אפשריות להתחלה
            for (int j = 0; j <= n - winLength; j++) {    // עובר על עמודות אפשריות להתחלה
                int v = arr[i][j].getval();               // ערך של התא ההתחלתי
                if (v != 2) {                             // לא ריק
                    boolean ok = true;
                    for (int k = 1; k < winLength; k++) { // בדיקה אלכסונית ↘
                        if (arr[i + k][j + k].getval() != v) {
                            ok = false;
                        }
                    }
                    if (ok) return v;
                }
            }
        }

        // --- בדיקה לפי אלכסונים משניים (↙) ---
        for (int i = 0; i <= n - winLength; i++) {        // שורות להתחלה
            for (int j = winLength - 1; j < n; j++) {     // עמודות להתחלה (מהצד הימני)
                int v = arr[i][j].getval();               // ערך של תא ראשון באלכסון
                if (v != 2) {                             // אם לא ריק
                    boolean ok = true;
                    for (int k = 1; k < winLength; k++) { // בודקים אלכסון ↙
                        if (arr[i + k][j - k].getval() != v) {
                            ok = false;
                        }
                    }
                    if (ok) return v;
                }
            }
        }

        // אם לא מצאנו שום רצף של 4
        return 2;  // אין מנצח
    }

}
