// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sfmmultimodalapp20250909;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.sfmmultimodalapp20250909.models.*;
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
     * @param request the request parameters of CreateAudioApp  CreateAudioAppRequest
     * @return CreateAudioAppResponse
     */
    CompletableFuture<CreateAudioAppResponse> createAudioApp(CreateAudioAppRequest request);

    /**
     * @param request the request parameters of CreateCommand  CreateCommandRequest
     * @return CreateCommandResponse
     */
    CompletableFuture<CreateCommandResponse> createCommand(CreateCommandRequest request);

    /**
     * @param request the request parameters of CreateMemory  CreateMemoryRequest
     * @return CreateMemoryResponse
     */
    CompletableFuture<CreateMemoryResponse> createMemory(CreateMemoryRequest request);

    /**
     * @param request the request parameters of CreateMmApp  CreateMmAppRequest
     * @return CreateMmAppResponse
     */
    CompletableFuture<CreateMmAppResponse> createMmApp(CreateMmAppRequest request);

    /**
     * @param request the request parameters of CreateProfile  CreateProfileRequest
     * @return CreateProfileResponse
     */
    CompletableFuture<CreateProfileResponse> createProfile(CreateProfileRequest request);

    /**
     * @param request the request parameters of DeleteCommand  DeleteCommandRequest
     * @return DeleteCommandResponse
     */
    CompletableFuture<DeleteCommandResponse> deleteCommand(DeleteCommandRequest request);

    /**
     * @param request the request parameters of DeleteMemory  DeleteMemoryRequest
     * @return DeleteMemoryResponse
     */
    CompletableFuture<DeleteMemoryResponse> deleteMemory(DeleteMemoryRequest request);

    /**
     * @param request the request parameters of DeleteMmApp  DeleteMmAppRequest
     * @return DeleteMmAppResponse
     */
    CompletableFuture<DeleteMmAppResponse> deleteMmApp(DeleteMmAppRequest request);

    /**
     * @param request the request parameters of DeleteProfile  DeleteProfileRequest
     * @return DeleteProfileResponse
     */
    CompletableFuture<DeleteProfileResponse> deleteProfile(DeleteProfileRequest request);

    /**
     * @param request the request parameters of DescribeCommand  DescribeCommandRequest
     * @return DescribeCommandResponse
     */
    CompletableFuture<DescribeCommandResponse> describeCommand(DescribeCommandRequest request);

    /**
     * @param request the request parameters of DescribeMmApp  DescribeMmAppRequest
     * @return DescribeMmAppResponse
     */
    CompletableFuture<DescribeMmAppResponse> describeMmApp(DescribeMmAppRequest request);

    /**
     * @param request the request parameters of DevicePage  DevicePageRequest
     * @return DevicePageResponse
     */
    CompletableFuture<DevicePageResponse> devicePage(DevicePageRequest request);

    /**
     * @param request the request parameters of DeviceUpdate  DeviceUpdateRequest
     * @return DeviceUpdateResponse
     */
    CompletableFuture<DeviceUpdateResponse> deviceUpdate(DeviceUpdateRequest request);

    /**
     * @param request the request parameters of InterruptForArbitration  InterruptForArbitrationRequest
     * @return InterruptForArbitrationResponse
     */
    CompletableFuture<InterruptForArbitrationResponse> interruptForArbitration(InterruptForArbitrationRequest request);

    /**
     * @param request the request parameters of ListCommand  ListCommandRequest
     * @return ListCommandResponse
     */
    CompletableFuture<ListCommandResponse> listCommand(ListCommandRequest request);

    /**
     * @param request the request parameters of ListDomain  ListDomainRequest
     * @return ListDomainResponse
     */
    CompletableFuture<ListDomainResponse> listDomain(ListDomainRequest request);

    /**
     * @param request the request parameters of ListMmApp  ListMmAppRequest
     * @return ListMmAppResponse
     */
    CompletableFuture<ListMmAppResponse> listMmApp(ListMmAppRequest request);

    /**
     * @param request the request parameters of ListPublishedMmApp  ListPublishedMmAppRequest
     * @return ListPublishedMmAppResponse
     */
    CompletableFuture<ListPublishedMmAppResponse> listPublishedMmApp(ListPublishedMmAppRequest request);

    /**
     * @param request the request parameters of ListVoice  ListVoiceRequest
     * @return ListVoiceResponse
     */
    CompletableFuture<ListVoiceResponse> listVoice(ListVoiceRequest request);

    /**
     * @param request the request parameters of MmAppBindingMcp  MmAppBindingMcpRequest
     * @return MmAppBindingMcpResponse
     */
    CompletableFuture<MmAppBindingMcpResponse> mmAppBindingMcp(MmAppBindingMcpRequest request);

    /**
     * @param request the request parameters of MmAppBindingRag  MmAppBindingRagRequest
     * @return MmAppBindingRagResponse
     */
    CompletableFuture<MmAppBindingRagResponse> mmAppBindingRag(MmAppBindingRagRequest request);

    /**
     * @param request the request parameters of PatchMemoryConfig  PatchMemoryConfigRequest
     * @return PatchMemoryConfigResponse
     */
    CompletableFuture<PatchMemoryConfigResponse> patchMemoryConfig(PatchMemoryConfigRequest request);

    /**
     * @param request the request parameters of PublishMmApp  PublishMmAppRequest
     * @return PublishMmAppResponse
     */
    CompletableFuture<PublishMmAppResponse> publishMmApp(PublishMmAppRequest request);

    /**
     * @param request the request parameters of QueryAppQuota  QueryAppQuotaRequest
     * @return QueryAppQuotaResponse
     */
    CompletableFuture<QueryAppQuotaResponse> queryAppQuota(QueryAppQuotaRequest request);

    /**
     * @param request the request parameters of QueryMemoryConfig  QueryMemoryConfigRequest
     * @return QueryMemoryConfigResponse
     */
    CompletableFuture<QueryMemoryConfigResponse> queryMemoryConfig(QueryMemoryConfigRequest request);

    /**
     * @param request the request parameters of QueryMemoryList  QueryMemoryListRequest
     * @return QueryMemoryListResponse
     */
    CompletableFuture<QueryMemoryListResponse> queryMemoryList(QueryMemoryListRequest request);

    /**
     * @param request the request parameters of QueryProfile  QueryProfileRequest
     * @return QueryProfileResponse
     */
    CompletableFuture<QueryProfileResponse> queryProfile(QueryProfileRequest request);

    /**
     * @param request the request parameters of QuerySelectOptions  QuerySelectOptionsRequest
     * @return QuerySelectOptionsResponse
     */
    CompletableFuture<QuerySelectOptionsResponse> querySelectOptions(QuerySelectOptionsRequest request);

    /**
     * @param request the request parameters of QueryUserProfile  QueryUserProfileRequest
     * @return QueryUserProfileResponse
     */
    CompletableFuture<QueryUserProfileResponse> queryUserProfile(QueryUserProfileRequest request);

    /**
     * @param request the request parameters of UpdateAudioAppAndBinding  UpdateAudioAppAndBindingRequest
     * @return UpdateAudioAppAndBindingResponse
     */
    CompletableFuture<UpdateAudioAppAndBindingResponse> updateAudioAppAndBinding(UpdateAudioAppAndBindingRequest request);

    /**
     * @param request the request parameters of UpdateCommand  UpdateCommandRequest
     * @return UpdateCommandResponse
     */
    CompletableFuture<UpdateCommandResponse> updateCommand(UpdateCommandRequest request);

    /**
     * @param request the request parameters of UpdateMemory  UpdateMemoryRequest
     * @return UpdateMemoryResponse
     */
    CompletableFuture<UpdateMemoryResponse> updateMemory(UpdateMemoryRequest request);

    /**
     * @param request the request parameters of UpdateMmApp  UpdateMmAppRequest
     * @return UpdateMmAppResponse
     */
    CompletableFuture<UpdateMmAppResponse> updateMmApp(UpdateMmAppRequest request);

    /**
     * @param request the request parameters of UpdateMmAppAndBinding  UpdateMmAppAndBindingRequest
     * @return UpdateMmAppAndBindingResponse
     */
    CompletableFuture<UpdateMmAppAndBindingResponse> updateMmAppAndBinding(UpdateMmAppAndBindingRequest request);

    /**
     * @param request the request parameters of UpdateMmAppMemory  UpdateMmAppMemoryRequest
     * @return UpdateMmAppMemoryResponse
     */
    CompletableFuture<UpdateMmAppMemoryResponse> updateMmAppMemory(UpdateMmAppMemoryRequest request);

    /**
     * @param request the request parameters of UpdateMmAppRag  UpdateMmAppRagRequest
     * @return UpdateMmAppRagResponse
     */
    CompletableFuture<UpdateMmAppRagResponse> updateMmAppRag(UpdateMmAppRagRequest request);

    /**
     * @param request the request parameters of UpdateMmAppRagConfig  UpdateMmAppRagConfigRequest
     * @return UpdateMmAppRagConfigResponse
     */
    CompletableFuture<UpdateMmAppRagConfigResponse> updateMmAppRagConfig(UpdateMmAppRagConfigRequest request);

    /**
     * @param request the request parameters of UpdateMmAppRagWeight  UpdateMmAppRagWeightRequest
     * @return UpdateMmAppRagWeightResponse
     */
    CompletableFuture<UpdateMmAppRagWeightResponse> updateMmAppRagWeight(UpdateMmAppRagWeightRequest request);

    /**
     * @param request the request parameters of UpdateMmAppTransition  UpdateMmAppTransitionRequest
     * @return UpdateMmAppTransitionResponse
     */
    CompletableFuture<UpdateMmAppTransitionResponse> updateMmAppTransition(UpdateMmAppTransitionRequest request);

    /**
     * @param request the request parameters of UpdateProfile  UpdateProfileRequest
     * @return UpdateProfileResponse
     */
    CompletableFuture<UpdateProfileResponse> updateProfile(UpdateProfileRequest request);

}
