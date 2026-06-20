package com.example.dronefleet.ui.detail;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2 = {"Lcom/example/dronefleet/ui/detail/DroneDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/example/dronefleet/data/repository/DroneRepository;", "(Lcom/example/dronefleet/data/repository/DroneRepository;)V", "_droneId", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "drone", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/example/dronefleet/data/model/Drone;", "getDrone", "()Lkotlinx/coroutines/flow/StateFlow;", "loadDrone", "", "id", "app_debug"})
@kotlin.OptIn(markerClass = {kotlinx.coroutines.ExperimentalCoroutinesApi.class})
public final class DroneDetailViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.dronefleet.data.repository.DroneRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _droneId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.dronefleet.data.model.Drone> drone = null;
    
    public DroneDetailViewModel(@org.jetbrains.annotations.NotNull()
    com.example.dronefleet.data.repository.DroneRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.dronefleet.data.model.Drone> getDrone() {
        return null;
    }
    
    public final void loadDrone(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
}