package com.nammamela.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0019\u0010%\u001a\u00020&2\u0006\u0010\'\u001a\u00020\u0012H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010(J\'\u0010)\u001a\u00020&2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\r2\u0006\u0010,\u001a\u00020+H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010-J!\u0010.\u001a\u00020&2\u0006\u0010/\u001a\u00020+2\u0006\u0010,\u001a\u00020+H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00100J\u0019\u00101\u001a\u00020&2\u0006\u00102\u001a\u00020\u0018H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00103J\u0019\u00104\u001a\u00020&2\u0006\u00102\u001a\u00020\u0018H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00103J\u0013\u00105\u001a\u0004\u0018\u00010!H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00106J\u0019\u00107\u001a\u00020&2\u0006\u00108\u001a\u00020!H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00109R\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0010R\u0019\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0010R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00180\f\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006:"}, d2 = {"Lcom/nammamela/data/repository/NammaMelaRepository;", "", "playDao", "Lcom/nammamela/data/db/PlayDao;", "seatDao", "Lcom/nammamela/data/db/SeatDao;", "castDao", "Lcom/nammamela/data/db/CastDao;", "fanCommentDao", "Lcom/nammamela/data/db/FanCommentDao;", "(Lcom/nammamela/data/db/PlayDao;Lcom/nammamela/data/db/SeatDao;Lcom/nammamela/data/db/CastDao;Lcom/nammamela/data/db/FanCommentDao;)V", "allCast", "Landroidx/lifecycle/LiveData;", "", "Lcom/nammamela/model/CastMember;", "getAllCast", "()Landroidx/lifecycle/LiveData;", "allComments", "Lcom/nammamela/model/FanComment;", "getAllComments", "allSeats", "Lcom/nammamela/model/Seat;", "getAllSeats", "availableCount", "", "getAvailableCount", "bookedCount", "getBookedCount", "mainCast", "getMainCast", "supportCast", "getSupportCast", "tonightPlay", "Lcom/nammamela/model/Play;", "getTonightPlay", "totalCount", "getTotalCount", "addComment", "", "comment", "(Lcom/nammamela/model/FanComment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bookMultipleSeats", "seatIds", "", "bookedByName", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bookSeat", "seatId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clapForComment", "commentId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteComment", "getTonightPlaySync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePlay", "play", "(Lcom/nammamela/model/Play;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class NammaMelaRepository {
    @org.jetbrains.annotations.NotNull
    private final com.nammamela.data.db.PlayDao playDao = null;
    @org.jetbrains.annotations.NotNull
    private final com.nammamela.data.db.SeatDao seatDao = null;
    @org.jetbrains.annotations.NotNull
    private final com.nammamela.data.db.CastDao castDao = null;
    @org.jetbrains.annotations.NotNull
    private final com.nammamela.data.db.FanCommentDao fanCommentDao = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<com.nammamela.model.Play> tonightPlay = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<java.util.List<com.nammamela.model.Seat>> allSeats = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<java.lang.Integer> availableCount = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<java.lang.Integer> bookedCount = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<java.lang.Integer> totalCount = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<java.util.List<com.nammamela.model.CastMember>> mainCast = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<java.util.List<com.nammamela.model.CastMember>> supportCast = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<java.util.List<com.nammamela.model.CastMember>> allCast = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<java.util.List<com.nammamela.model.FanComment>> allComments = null;
    
    public NammaMelaRepository(@org.jetbrains.annotations.NotNull
    com.nammamela.data.db.PlayDao playDao, @org.jetbrains.annotations.NotNull
    com.nammamela.data.db.SeatDao seatDao, @org.jetbrains.annotations.NotNull
    com.nammamela.data.db.CastDao castDao, @org.jetbrains.annotations.NotNull
    com.nammamela.data.db.FanCommentDao fanCommentDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<com.nammamela.model.Play> getTonightPlay() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object updatePlay(@org.jetbrains.annotations.NotNull
    com.nammamela.model.Play play, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object getTonightPlaySync(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.nammamela.model.Play> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.util.List<com.nammamela.model.Seat>> getAllSeats() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.lang.Integer> getAvailableCount() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.lang.Integer> getBookedCount() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.lang.Integer> getTotalCount() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object bookSeat(@org.jetbrains.annotations.NotNull
    java.lang.String seatId, @org.jetbrains.annotations.NotNull
    java.lang.String bookedByName, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object bookMultipleSeats(@org.jetbrains.annotations.NotNull
    java.util.List<java.lang.String> seatIds, @org.jetbrains.annotations.NotNull
    java.lang.String bookedByName, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.util.List<com.nammamela.model.CastMember>> getMainCast() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.util.List<com.nammamela.model.CastMember>> getSupportCast() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.util.List<com.nammamela.model.CastMember>> getAllCast() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.util.List<com.nammamela.model.FanComment>> getAllComments() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object addComment(@org.jetbrains.annotations.NotNull
    com.nammamela.model.FanComment comment, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object clapForComment(int commentId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object deleteComment(int commentId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}