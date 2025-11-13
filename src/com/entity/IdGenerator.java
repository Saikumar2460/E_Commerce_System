package com.entity;

public class IdGenerator
{
	private static int currentID = 100;
	public static int generateId()
	{
		return currentID++;
	}
}
