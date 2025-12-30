public class TeamCompositionDemo {

    // Player class
    static class Player {
        private String name;

        public Player(String name) {
            this.name = name;
        }

        public void showPlayer() {
            System.out.println("Player: " + name);
        }
    }

    // Team class
    static class Team {
        private Player[] players;

        public Team(String[] playerNames) {
            players = new Player[playerNames.length];
            for (int i = 0; i < playerNames.length; i++) {
                players[i] = new Player(playerNames[i]);
            }
        }

        public void showTeam() {
            for (Player player : players) {
                player.showPlayer();
            }
        }
    }

    // Main method
    public static void main(String[] args) {
        String[] names = {"Alice", "Bob", "Charlie"};
        Team team = new Team(names);

        System.out.println("Team players:");
        team.showTeam();

        // Set team to null
        team = null;

        System.out.println("\nTeam set to null, players cannot be accessed now.");
    }
}
