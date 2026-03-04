public class OOPSBannerAppUC4 {

    public static void main(String[] args) {

        // UC4: Banner lines stored in an array
        String[] banner = {
            " *****   *****   *****   ***** ",
            "*     * *     * *     * *     *",
            "*     * *     * *     * *      ",
            "*     * *     * *     *  ***** ",
            "*     * *     * *     *       *",
            "*     * *     * *     * *     *",
            " *****   *****   *****   ***** "
        };

        // Print banner using loop
        for (String line : banner) {
            System.out.println(line);
        }
    }
}