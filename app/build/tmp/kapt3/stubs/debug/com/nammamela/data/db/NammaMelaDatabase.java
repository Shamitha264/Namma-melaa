package com.nammamela.data.db;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\'\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&\u00a8\u0006\f"}, d2 = {"Lcom/nammamela/data/db/NammaMelaDatabase;", "Landroidx/room/RoomDatabase;", "()V", "castDao", "Lcom/nammamela/data/db/CastDao;", "fanCommentDao", "Lcom/nammamela/data/db/FanCommentDao;", "playDao", "Lcom/nammamela/data/db/PlayDao;", "seatDao", "Lcom/nammamela/data/db/SeatDao;", "Companion", "app_debug"})
@androidx.room.Database(entities = {com.nammamela.model.Play.class, com.nammamela.model.Seat.class, com.nammamela.model.CastMember.class, com.nammamela.model.FanComment.class}, version = 1, exportSchema = false)
@androidx.room.TypeConverters(value = {com.nammamela.data.db.Converters.class})
public abstract class NammaMelaDatabase extends androidx.room.RoomDatabase {
    @kotlin.jvm.Volatile
    @org.jetbrains.annotations.Nullable
    private static volatile com.nammamela.data.db.NammaMelaDatabase INSTANCE;
    @org.jetbrains.annotations.NotNull
    public static final com.nammamela.data.db.NammaMelaDatabase.Companion Companion = null;
    
    public NammaMelaDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public abstract com.nammamela.data.db.PlayDao playDao();
    
    @org.jetbrains.annotations.NotNull
    public abstract com.nammamela.data.db.SeatDao seatDao();
    
    @org.jetbrains.annotations.NotNull
    public abstract com.nammamela.data.db.CastDao castDao();
    
    @org.jetbrains.annotations.NotNull
    public abstract com.nammamela.data.db.FanCommentDao fanCommentDao();
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007J\u0019\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\f"}, d2 = {"Lcom/nammamela/data/db/NammaMelaDatabase$Companion;", "", "()V", "INSTANCE", "Lcom/nammamela/data/db/NammaMelaDatabase;", "getDatabase", "context", "Landroid/content/Context;", "populateInitialData", "", "db", "(Lcom/nammamela/data/db/NammaMelaDatabase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.nammamela.data.db.NammaMelaDatabase getDatabase(@org.jetbrains.annotations.NotNull
        android.content.Context context) {
            return null;
        }
        
        private final java.lang.Object populateInitialData(com.nammamela.data.db.NammaMelaDatabase db, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
            return null;
        }
    }
}