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

package com.quizzicalpixel.quizzicalpixeldungeon.plants;

import com.quizzicalpixel.quizzicalpixeldungeon.actors.Char;
import com.quizzicalpixel.quizzicalpixeldungeon.actors.buffs.BlobImmunity;
import com.quizzicalpixel.quizzicalpixeldungeon.actors.buffs.Buff;
import com.quizzicalpixel.quizzicalpixeldungeon.actors.hero.Hero;
import com.quizzicalpixel.quizzicalpixeldungeon.actors.hero.HeroSubClass;
import com.quizzicalpixel.quizzicalpixeldungeon.items.potions.PotionOfHealing;
import com.quizzicalpixel.quizzicalpixeldungeon.messages.Messages;
import com.quizzicalpixel.quizzicalpixeldungeon.sprites.ItemSpriteSheet;
import com.quizzicalpixel.quizzicalpixeldungeon.utils.GLog;

public class Mageroyal extends Plant {

	{
		image = 7;
		seedClass = Seed.class;
	}

	@Override
	public void activate( Char ch ) {

		if (ch != null) {
			PotionOfHealing.cure(ch);

			if (ch instanceof Hero) {
				GLog.i( Messages.get(this, "refreshed") );

				if (((Hero) ch).subClass == HeroSubClass.WARDEN){
					Buff.affect(ch, BlobImmunity.class, BlobImmunity.DURATION/2f);
				}
			}
		}
	}

	public static class Seed extends Plant.Seed {
		{
			image = ItemSpriteSheet.SEED_MAGEROYAL;

			plantClass = Mageroyal.class;
		}
	}
}