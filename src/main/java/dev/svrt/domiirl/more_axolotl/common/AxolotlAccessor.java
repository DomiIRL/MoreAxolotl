package dev.svrt.domiirl.more_axolotl.common;

/**
 * @author DomiIRL | https://github.com/DomiIRL
 * @since 1.0
 */
public interface AxolotlAccessor {

	void setLeaf(boolean leaf);
	boolean hasLeaf();

	float getLeafDurability();
	void setLeafDurability(float durability);

	int getMouthOpenTicks();
	void setMouthOpenTicks(int ticks);

	int getGuiAge();
	void setGuiAge(int age);

}
