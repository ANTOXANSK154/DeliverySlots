package ru.oop.dz.util;

import java.util.concurrent.atomic.AtomicLong;

//public final class IdGenerator {

  //  private static final AtomicLong counter = new AtomicLong(1);
  //  public static long nextId(){
   //     return counter.getAndIncrement();

        public class IdGenerator {
            private static long currentId = 1;

            public static Long nextId() {
                return currentId++;

    }
}

