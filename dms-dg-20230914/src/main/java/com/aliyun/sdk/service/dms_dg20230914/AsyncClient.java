// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_dg20230914;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.dms_dg20230914.models.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;

import java.util.concurrent.CompletableFuture;

public interface AsyncClient extends SdkAutoCloseable {

    static DefaultAsyncClientBuilder builder() {
        return new DefaultAsyncClientBuilder();
    }

    static AsyncClient create() {
        return builder().build();
    }

    /**
     * @param request the request parameters of AddDatabase  AddDatabaseRequest
     * @return AddDatabaseResponse
     */
    CompletableFuture<AddDatabaseResponse> addDatabase(AddDatabaseRequest request);

    /**
     * @param request the request parameters of AddDatabaseList  AddDatabaseListRequest
     * @return AddDatabaseListResponse
     */
    CompletableFuture<AddDatabaseListResponse> addDatabaseList(AddDatabaseListRequest request);

    /**
     * @param request the request parameters of CheckDGEnabled  CheckDGEnabledRequest
     * @return CheckDGEnabledResponse
     */
    CompletableFuture<CheckDGEnabledResponse> checkDGEnabled(CheckDGEnabledRequest request);

    /**
     * @param request the request parameters of ConnectDatabase  ConnectDatabaseRequest
     * @return ConnectDatabaseResponse
     */
    CompletableFuture<ConnectDatabaseResponse> connectDatabase(ConnectDatabaseRequest request);

    /**
     * @param request the request parameters of CreateGateway  CreateGatewayRequest
     * @return CreateGatewayResponse
     */
    CompletableFuture<CreateGatewayResponse> createGateway(CreateGatewayRequest request);

    /**
     * @param request the request parameters of CreateGatewayVerifyCode  CreateGatewayVerifyCodeRequest
     * @return CreateGatewayVerifyCodeResponse
     */
    CompletableFuture<CreateGatewayVerifyCodeResponse> createGatewayVerifyCode(CreateGatewayVerifyCodeRequest request);

    /**
     * @param request the request parameters of DeleteDatabase  DeleteDatabaseRequest
     * @return DeleteDatabaseResponse
     */
    CompletableFuture<DeleteDatabaseResponse> deleteDatabase(DeleteDatabaseRequest request);

    /**
     * @param request the request parameters of DeleteGateway  DeleteGatewayRequest
     * @return DeleteGatewayResponse
     */
    CompletableFuture<DeleteGatewayResponse> deleteGateway(DeleteGatewayRequest request);

    /**
     * @param request the request parameters of DeleteGatewayInstance  DeleteGatewayInstanceRequest
     * @return DeleteGatewayInstanceResponse
     */
    CompletableFuture<DeleteGatewayInstanceResponse> deleteGatewayInstance(DeleteGatewayInstanceRequest request);

    /**
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request);

    /**
     * @param request the request parameters of DownloadGatewayProgram  DownloadGatewayProgramRequest
     * @return DownloadGatewayProgramResponse
     */
    CompletableFuture<DownloadGatewayProgramResponse> downloadGatewayProgram(DownloadGatewayProgramRequest request);

    /**
     * @param request the request parameters of FindUserGatewayById  FindUserGatewayByIdRequest
     * @return FindUserGatewayByIdResponse
     */
    CompletableFuture<FindUserGatewayByIdResponse> findUserGatewayById(FindUserGatewayByIdRequest request);

    /**
     * @param request the request parameters of GetUserDatabases  GetUserDatabasesRequest
     * @return GetUserDatabasesResponse
     */
    CompletableFuture<GetUserDatabasesResponse> getUserDatabases(GetUserDatabasesRequest request);

    /**
     * @param request the request parameters of GetUserGatewayInstances  GetUserGatewayInstancesRequest
     * @return GetUserGatewayInstancesResponse
     */
    CompletableFuture<GetUserGatewayInstancesResponse> getUserGatewayInstances(GetUserGatewayInstancesRequest request);

    /**
     * @param request the request parameters of GetUserGateways  GetUserGatewaysRequest
     * @return GetUserGatewaysResponse
     */
    CompletableFuture<GetUserGatewaysResponse> getUserGateways(GetUserGatewaysRequest request);

    /**
     * @param request the request parameters of ListDatabaseAccessPoint  ListDatabaseAccessPointRequest
     * @return ListDatabaseAccessPointResponse
     */
    CompletableFuture<ListDatabaseAccessPointResponse> listDatabaseAccessPoint(ListDatabaseAccessPointRequest request);

    /**
     * @param request the request parameters of ModifyDatabase  ModifyDatabaseRequest
     * @return ModifyDatabaseResponse
     */
    CompletableFuture<ModifyDatabaseResponse> modifyDatabase(ModifyDatabaseRequest request);

    /**
     * @param request the request parameters of ModifyGateway  ModifyGatewayRequest
     * @return ModifyGatewayResponse
     */
    CompletableFuture<ModifyGatewayResponse> modifyGateway(ModifyGatewayRequest request);

    /**
     * @param request the request parameters of RetryDatabase  RetryDatabaseRequest
     * @return RetryDatabaseResponse
     */
    CompletableFuture<RetryDatabaseResponse> retryDatabase(RetryDatabaseRequest request);

    /**
     * @param request the request parameters of StopGateway  StopGatewayRequest
     * @return StopGatewayResponse
     */
    CompletableFuture<StopGatewayResponse> stopGateway(StopGatewayRequest request);

}
