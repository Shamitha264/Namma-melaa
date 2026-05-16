package com.nammamela.data.db;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0011\u0010\u0002\u001a\u00020\u0003H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0004J\u0011\u0010\u0005\u001a\u00020\u0003H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\'J\u0013\u0010\t\u001a\u0004\u0018\u00010\bH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\bH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\fJ\u0019\u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\bH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u000e"}, d2 = {"Lcom/nammamela/data/db/PlayDao;", "", "clearTonightFlag", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAll", "getTonightPlay", "Landroidx/lifecycle/LiveData;", "Lcom/nammamela/model/Play;", "getTonightPlaySync", "insertPlay", "play", "(Lcom/nammamela/model/Play;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePlay", "app_debug"})
@androidx.room.Dao
public abstract interface PlayDao {
    
    @androidx.room.Query(value = "SELECT * FROM plays WHERE isTonight = 1 LIMIT 1")
    @org.jetbrains.annotations.NotNull
    public abstract androidx.lifecycle.LiveData<com.nammamela.model.Play> getTonightPlay();
    
    @androidx.room.Query(value = "SELECT * FROM plays WHERE isTonight = 1 LIMIT 1")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getTonightPlaySync(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.nammamela.model.Play> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object insertPlay(@org.jetbrains.annotations.NotNull
    com.nammamela.model.Play play, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Update
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object updatePlay(@org.jetbrains.annotations.NotNull
    com.nammamela.model.Play play, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE plays SET isTonight = 0")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object clearTonightFlag(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM plays")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object deleteAll(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}