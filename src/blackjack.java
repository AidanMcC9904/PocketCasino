import java.util.*;
final Scanner in = new Scanner(System.in);
        int wins=0, losses=0, pushes=0;


void run(){
    println("\n=== Blackjack: You vs the Robot Dealer ===");
    println("Dealer stands on all 17. Press 'h' to hit, 's' to stand, 'q' to quit.\n");
    while (true){
        String again = playRound();
        if (again.equals("q")) break;
    }
    println("\nFinal record → Wins:"+wins+" Losses:"+losses+" Pushes:"+pushes);
    println("Thanks for playing!");
}


String playRound(){
    Hand player = new Hand();
    Hand dealer = new Hand();
    player.add(deck.draw()); player.add(deck.draw());
    dealer.add(deck.draw()); dealer.add(deck.draw());


    println("\n-- New Round --");
    println("Dealer shows: " + dealer.cards.get(0));
    println("Your hand: " + player);


// Naturals check
    boolean playerBJ = player.isBlackjack();
    boolean dealerBJ = dealer.isBlackjack();
    if (playerBJ || dealerBJ){
        revealDealer(dealer);
        if (playerBJ && dealerBJ){
            pushes++; println("Both have blackjack. Push.");
        } else if (playerBJ){
            wins++; println("Blackjack! You win.");
        } else {
            losses++; println("Dealer blackjack. You lose.");
        }
        return promptAgain();
    }


// Player turn
    while (true){
        String choice = prompt("Hit or stand? [h/s/q] ").toLowerCase();
        if (choice.equals("q")) return "q";
        if (choice.equals("h")){
            player.add(deck.draw());
            println("You drew: " + player.cards.get(player.cards.size()-1));
            println("Your hand: " + player);
            if (player.isBust()){
                losses++; println("Bust! You lose.");
                return promptAgain();
            }
        } else if (choice.equals("s")){
            break;
        }
    }


// Dealer turn (stands on all 17)
    revealDealer(dealer);
    while (dealer.value() < 17){
        dealer.add(deck.draw());
        println("Dealer draws: " + dealer.cards.get(dealer.cards.size()-1) + " → " + dealer.value());
    }
    if (dealer.isBust()){
        wins++; println("Dealer busts. You win!");
        return promptAgain();
    }


// Compare totals
    int pv = player.value();
    int dv = dealer.value();
    if (pv > dv){ wins++; println("You: "+pv+" vs Dealer: "+dv+" → You win!"); }
    else if (pv < dv){ losses++; println("You: "+pv+" vs Dealer: "+dv+" → You lose."); }
    else { pushes++; println("You: "+pv+" vs Dealer: "+dv+" → Push."); }
    return promptAgain();
}


void revealDealer(Hand dealer){
    println("Dealer's hand: " + dealer);
}


String promptAgain(){
    while (true){
        String s = prompt("Play another round? [y/n] ").toLowerCase();
        if (s.equals("n")) return "q";
        if (s.equals("y")) return "y";
    }
}


String prompt(String msg){ System.out.print(msg); return in.nextLine().trim(); }
void println(String s){ System.out.println(s); }
}
        }