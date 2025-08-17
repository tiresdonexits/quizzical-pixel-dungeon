/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2025 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.quizzicalpixel.quizzicalpixeldungeon.levels.traps;

import com.quizzicalpixel.quizzicalpixeldungeon.actors.Actor;
import com.quizzicalpixel.quizzicalpixeldungeon.actors.Char;
import com.quizzicalpixel.quizzicalpixeldungeon.actors.buffs.Bleeding;
import com.quizzicalpixel.quizzicalpixeldungeon.actors.buffs.Buff;
import com.quizzicalpixel.quizzicalpixeldungeon.actors.buffs.Cripple;
import com.quizzicalpixel.quizzicalpixeldungeon.actors.mobs.Mob;
import com.quizzicalpixel.quizzicalpixeldungeon.effects.Wound;

public class GrippingTrap extends Trap {

	{
		color = GREY;
		shape = DOTS;

		disarmedByActivation = false;
		avoidsHallways = true;
	}

	@Override
	public void activate() {

		Char c = Actor.findChar( pos );

		if (c != null && !c.flying) {
			if (c instanceof Mob) {
				Buff.prolong(c, Trap.HazardAssistTracker.class, HazardAssistTracker.DURATION);
			}
			int damage = Math.max( 0,  (2 + scalingDepth()/2) - c.drRoll()/2 );
			Buff.affect( c, Bleeding.class ).set( damage );
			Buff.prolong( c, Cripple.class, Cripple.DURATION);
			Wound.hit( c );
		} else {
			Wound.hit( pos );
		}

	}
}
