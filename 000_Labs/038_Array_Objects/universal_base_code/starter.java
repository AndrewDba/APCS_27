/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		// 1. Create arrays for 100 Warriors and 100 Wizards
		Warrior[] warriors = new Warrior[100];
		Wizard[] wizards = new Wizard[100];

		
		for (int i = 0; i < 100; i++) {
			warriors[i] = new Warrior();
			wizards[i] = new Wizard();
		}

		
		int wizardIndex = 0;
		int warriorIndex = 0;

		
		
		while (wizardIndex < wizards.length && warriorIndex < warriors.length) {
		if(wizards[wizardIndex].isDead()) {
			wizardIndex++;
		}else if(warriors[warriorIndex].isDead()) {
			warriorIndex++;
		}else{
			wizards[wizardIndex].attack(warriors[warriorIndex]);
			warriors[warriorIndex].attack(wizards[wizardIndex]);
		}
			if (warriors[warriorIndex].isDead()) {
			warriorIndex++;
		
		}
		}
		
			

		
		if (warriorIndex >= warriors.length) {
			System.out.println("Wizards win the war!");
			int wizardsLeft = Math.max(0, wizards.length - wizardIndex);
		System.out.println("Wizards won with " + wizardsLeft + " left in tehier army");
		} else {
			System.out.println("Warriors win the war!");
			int warriorsLeft = Math.max(0, warriors.length - warriorIndex);
			System.out.println("Warriors won with " + warriorsLeft + " left in tehier army");
		}
	

	}
}
