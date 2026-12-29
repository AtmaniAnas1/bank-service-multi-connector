package ma.formations.multiconnector.presentation.grpc;

import io.grpc.Status;
import ma.formations.multiconnector.service.exception.BusinessException;
import net.devh.boot.grpc.server.advice.GrpcAdvice;
import net.devh.boot.grpc.server.advice.GrpcExceptionHandler;

/**
 * Equivalent gRPC de ExceptionHandlerController (REST) : le client recoit le message
 * de la regle de gestion non respectee au lieu d'un statut UNKNOWN sans detail.
 */
@GrpcAdvice
public class GrpcExceptionHandlerController {

    @GrpcExceptionHandler(BusinessException.class)
    public Status handleBusinessException(BusinessException ex) {
        return Status.INVALID_ARGUMENT.withDescription(ex.getMessage());
    }
}
