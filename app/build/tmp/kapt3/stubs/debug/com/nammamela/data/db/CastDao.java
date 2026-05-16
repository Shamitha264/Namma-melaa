package com.nammamela.data.db;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\'J\u0011\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\bJ\u0014\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\'J\u0014\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\'J\u001f\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0013"}, d2 = {"Lcom/nammamela/data/db/CastDao;", "", "getAllCast", "Landroidx/lifecycle/LiveData;", "", "Lcom/nammamela/model/CastMember;", "getCount", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMainCast", "getSupportCast", "insertAllCast", "", "members", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertCastMember", "member", "(Lcom/nammamela/model/CastMember;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCastMember", "app_debug"})
@androidx.room.Dao
public abstract interface CastDao {
    
    @androidx.room.Query(value = "SELECT * FROM cast_members ORDER BY CASE roleType WHEN \'lead\' THEN 1 WHEN \'comedian\' THEN 2 WHEN \'singer\' THEN 3 ELSE 4 END")
    @org.jetbrains.annotations.NotNull
    public abstract androidx.lifecycle.LiveData<java.util.List<com.nammamela.model.CastMember>> getAllCast();
    
    @androidx.room.Query(value = "SELECT * FROM cast_members WHERE roleType IN (\'lead\',\'comedian\',\'singer\')")
    @org.jetbrains.annotations.NotNull
    public abstract androidx.lifecycle.LiveData<java.util.List<com.nammamela.model.CastMember>> getMainCast();
    
    @androidx.room.Query(value = "SELECT * FROM cast_members WHERE roleType = \'support\'")
    @org.jetbrains.annotations.NotNull
    public abstract androidx.lifecycle.LiveData<java.util.List<com.nammamela.model.CastMember>> getSupportCast();
    
    @androidx.room.Insert(onConflict = 5)
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object insertCastMember(@org.jetbrains.annotations.NotNull
    com.nammamela.model.CastMember member, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 5)
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object insertAllCast(@org.jetbrains.annotations.NotNull
    java.util.List<com.nammamela.model.CastMember> members, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM cast_members")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getCount(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Update
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object updateCastMember(@org.jetbrains.annotations.NotNull
    com.nammamela.model.CastMember member, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}