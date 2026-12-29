// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloud_siem20220616;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.cloud_siem20220616.models.*;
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
     * <b>description</b> :
     * <p>Before you call this operation to add a data source, complete the following prerequisites in sequence:</p>
     * <ol>
     * <li>Call the AddCloudVendorAccountAK operation of Security Center to add the AccessKey pair configuration of the multi-cloud account.</li>
     * <li>Call the BindAccount operation to bind the multi-cloud account.</li>
     * <li>Call this operation (AddDataSource) to add a data source under the bound multi-cloud account.</li>
     * </ol>
     * 
     * @param request the request parameters of AddDataSource  AddDataSourceRequest
     * @return AddDataSourceResponse
     */
    CompletableFuture<AddDataSourceResponse> addDataSource(AddDataSourceRequest request);

    /**
     * <b>description</b> :
     * <p>Before calling this operation to add logs for a data source, complete the following prerequisites in sequence:</p>
     * <ol>
     * <li>Call the EnableAccessForCloudSiem operation to enable the SIEM service role.</li>
     * <li>Call the BindAccount operation to bind a multi-cloud account. You must provide the AccessKey of the third-party cloud provider.</li>
     * <li>Call the AddDataSource operation to create a data source instance and obtain the DataSourceInstanceId.</li>
     * </ol>
     * 
     * @param request the request parameters of AddDataSourceLog  AddDataSourceLogRequest
     * @return AddDataSourceLogResponse
     */
    CompletableFuture<AddDataSourceLogResponse> addDataSourceLog(AddDataSourceLogRequest request);

    /**
     * @param request the request parameters of AddUserSourceLogConfig  AddUserSourceLogConfigRequest
     * @return AddUserSourceLogConfigResponse
     */
    CompletableFuture<AddUserSourceLogConfigResponse> addUserSourceLogConfig(AddUserSourceLogConfigRequest request);

    /**
     * @param request the request parameters of BindAccount  BindAccountRequest
     * @return BindAccountResponse
     */
    CompletableFuture<BindAccountResponse> bindAccount(BindAccountRequest request);

    /**
     * @param request the request parameters of CloseDelivery  CloseDeliveryRequest
     * @return CloseDeliveryResponse
     */
    CompletableFuture<CloseDeliveryResponse> closeDelivery(CloseDeliveryRequest request);

    /**
     * @param request the request parameters of DeleteAutomateResponseConfig  DeleteAutomateResponseConfigRequest
     * @return DeleteAutomateResponseConfigResponse
     */
    CompletableFuture<DeleteAutomateResponseConfigResponse> deleteAutomateResponseConfig(DeleteAutomateResponseConfigRequest request);

    /**
     * @param request the request parameters of DeleteBindAccount  DeleteBindAccountRequest
     * @return DeleteBindAccountResponse
     */
    CompletableFuture<DeleteBindAccountResponse> deleteBindAccount(DeleteBindAccountRequest request);

    /**
     * @param request the request parameters of DeleteCustomizeRule  DeleteCustomizeRuleRequest
     * @return DeleteCustomizeRuleResponse
     */
    CompletableFuture<DeleteCustomizeRuleResponse> deleteCustomizeRule(DeleteCustomizeRuleRequest request);

    /**
     * @param request the request parameters of DeleteDataSource  DeleteDataSourceRequest
     * @return DeleteDataSourceResponse
     */
    CompletableFuture<DeleteDataSourceResponse> deleteDataSource(DeleteDataSourceRequest request);

    /**
     * @param request the request parameters of DeleteDataSourceLog  DeleteDataSourceLogRequest
     * @return DeleteDataSourceLogResponse
     */
    CompletableFuture<DeleteDataSourceLogResponse> deleteDataSourceLog(DeleteDataSourceLogRequest request);

    /**
     * @param request the request parameters of DeleteWhiteRuleList  DeleteWhiteRuleListRequest
     * @return DeleteWhiteRuleListResponse
     */
    CompletableFuture<DeleteWhiteRuleListResponse> deleteWhiteRuleList(DeleteWhiteRuleListRequest request);

    /**
     * @param request the request parameters of DescribeAggregateFunction  DescribeAggregateFunctionRequest
     * @return DescribeAggregateFunctionResponse
     */
    CompletableFuture<DescribeAggregateFunctionResponse> describeAggregateFunction(DescribeAggregateFunctionRequest request);

    /**
     * @param request the request parameters of DescribeAlertScene  DescribeAlertSceneRequest
     * @return DescribeAlertSceneResponse
     */
    CompletableFuture<DescribeAlertSceneResponse> describeAlertScene(DescribeAlertSceneRequest request);

    /**
     * @param request the request parameters of DescribeAlertSceneByEvent  DescribeAlertSceneByEventRequest
     * @return DescribeAlertSceneByEventResponse
     */
    CompletableFuture<DescribeAlertSceneByEventResponse> describeAlertSceneByEvent(DescribeAlertSceneByEventRequest request);

    /**
     * @param request the request parameters of DescribeAlertSource  DescribeAlertSourceRequest
     * @return DescribeAlertSourceResponse
     */
    CompletableFuture<DescribeAlertSourceResponse> describeAlertSource(DescribeAlertSourceRequest request);

    /**
     * @param request the request parameters of DescribeAlertSourceWithEvent  DescribeAlertSourceWithEventRequest
     * @return DescribeAlertSourceWithEventResponse
     */
    CompletableFuture<DescribeAlertSourceWithEventResponse> describeAlertSourceWithEvent(DescribeAlertSourceWithEventRequest request);

    /**
     * @param request the request parameters of DescribeAlertType  DescribeAlertTypeRequest
     * @return DescribeAlertTypeResponse
     */
    CompletableFuture<DescribeAlertTypeResponse> describeAlertType(DescribeAlertTypeRequest request);

    /**
     * @param request the request parameters of DescribeAlerts  DescribeAlertsRequest
     * @return DescribeAlertsResponse
     */
    CompletableFuture<DescribeAlertsResponse> describeAlerts(DescribeAlertsRequest request);

    /**
     * @param request the request parameters of DescribeAlertsCount  DescribeAlertsCountRequest
     * @return DescribeAlertsCountResponse
     */
    CompletableFuture<DescribeAlertsCountResponse> describeAlertsCount(DescribeAlertsCountRequest request);

    /**
     * @param request the request parameters of DescribeAlertsWithEntity  DescribeAlertsWithEntityRequest
     * @return DescribeAlertsWithEntityResponse
     */
    CompletableFuture<DescribeAlertsWithEntityResponse> describeAlertsWithEntity(DescribeAlertsWithEntityRequest request);

    /**
     * @param request the request parameters of DescribeAlertsWithEvent  DescribeAlertsWithEventRequest
     * @return DescribeAlertsWithEventResponse
     */
    CompletableFuture<DescribeAlertsWithEventResponse> describeAlertsWithEvent(DescribeAlertsWithEventRequest request);

    /**
     * @param request the request parameters of DescribeAuth  DescribeAuthRequest
     * @return DescribeAuthResponse
     */
    CompletableFuture<DescribeAuthResponse> describeAuth(DescribeAuthRequest request);

    /**
     * @param request the request parameters of DescribeAutomateResponseConfigCounter  DescribeAutomateResponseConfigCounterRequest
     * @return DescribeAutomateResponseConfigCounterResponse
     */
    CompletableFuture<DescribeAutomateResponseConfigCounterResponse> describeAutomateResponseConfigCounter(DescribeAutomateResponseConfigCounterRequest request);

    /**
     * @param request the request parameters of DescribeAutomateResponseConfigFeature  DescribeAutomateResponseConfigFeatureRequest
     * @return DescribeAutomateResponseConfigFeatureResponse
     */
    CompletableFuture<DescribeAutomateResponseConfigFeatureResponse> describeAutomateResponseConfigFeature(DescribeAutomateResponseConfigFeatureRequest request);

    /**
     * @param request the request parameters of DescribeCloudSiemAssets  DescribeCloudSiemAssetsRequest
     * @return DescribeCloudSiemAssetsResponse
     */
    CompletableFuture<DescribeCloudSiemAssetsResponse> describeCloudSiemAssets(DescribeCloudSiemAssetsRequest request);

    /**
     * @param request the request parameters of DescribeCloudSiemAssetsCounter  DescribeCloudSiemAssetsCounterRequest
     * @return DescribeCloudSiemAssetsCounterResponse
     */
    CompletableFuture<DescribeCloudSiemAssetsCounterResponse> describeCloudSiemAssetsCounter(DescribeCloudSiemAssetsCounterRequest request);

    /**
     * @param request the request parameters of DescribeCloudSiemEventDetail  DescribeCloudSiemEventDetailRequest
     * @return DescribeCloudSiemEventDetailResponse
     */
    CompletableFuture<DescribeCloudSiemEventDetailResponse> describeCloudSiemEventDetail(DescribeCloudSiemEventDetailRequest request);

    /**
     * @param request the request parameters of DescribeCloudSiemEvents  DescribeCloudSiemEventsRequest
     * @return DescribeCloudSiemEventsResponse
     */
    CompletableFuture<DescribeCloudSiemEventsResponse> describeCloudSiemEvents(DescribeCloudSiemEventsRequest request);

    /**
     * @param request the request parameters of DescribeCustomizeRuleCount  DescribeCustomizeRuleCountRequest
     * @return DescribeCustomizeRuleCountResponse
     */
    CompletableFuture<DescribeCustomizeRuleCountResponse> describeCustomizeRuleCount(DescribeCustomizeRuleCountRequest request);

    /**
     * @param request the request parameters of DescribeCustomizeRuleTest  DescribeCustomizeRuleTestRequest
     * @return DescribeCustomizeRuleTestResponse
     */
    CompletableFuture<DescribeCustomizeRuleTestResponse> describeCustomizeRuleTest(DescribeCustomizeRuleTestRequest request);

    /**
     * @param request the request parameters of DescribeCustomizeRuleTestHistogram  DescribeCustomizeRuleTestHistogramRequest
     * @return DescribeCustomizeRuleTestHistogramResponse
     */
    CompletableFuture<DescribeCustomizeRuleTestHistogramResponse> describeCustomizeRuleTestHistogram(DescribeCustomizeRuleTestHistogramRequest request);

    /**
     * @param request the request parameters of DescribeDataSourceInstance  DescribeDataSourceInstanceRequest
     * @return DescribeDataSourceInstanceResponse
     */
    CompletableFuture<DescribeDataSourceInstanceResponse> describeDataSourceInstance(DescribeDataSourceInstanceRequest request);

    /**
     * @param request the request parameters of DescribeDataSourceParameters  DescribeDataSourceParametersRequest
     * @return DescribeDataSourceParametersResponse
     */
    CompletableFuture<DescribeDataSourceParametersResponse> describeDataSourceParameters(DescribeDataSourceParametersRequest request);

    /**
     * @param request the request parameters of DescribeDisposeAndPlaybook  DescribeDisposeAndPlaybookRequest
     * @return DescribeDisposeAndPlaybookResponse
     */
    CompletableFuture<DescribeDisposeAndPlaybookResponse> describeDisposeAndPlaybook(DescribeDisposeAndPlaybookRequest request);

    /**
     * @param request the request parameters of DescribeDisposeStrategyPlaybook  DescribeDisposeStrategyPlaybookRequest
     * @return DescribeDisposeStrategyPlaybookResponse
     */
    CompletableFuture<DescribeDisposeStrategyPlaybookResponse> describeDisposeStrategyPlaybook(DescribeDisposeStrategyPlaybookRequest request);

    /**
     * @param request the request parameters of DescribeEntityInfo  DescribeEntityInfoRequest
     * @return DescribeEntityInfoResponse
     */
    CompletableFuture<DescribeEntityInfoResponse> describeEntityInfo(DescribeEntityInfoRequest request);

    /**
     * @param request the request parameters of DescribeEventCountByThreatLevel  DescribeEventCountByThreatLevelRequest
     * @return DescribeEventCountByThreatLevelResponse
     */
    CompletableFuture<DescribeEventCountByThreatLevelResponse> describeEventCountByThreatLevel(DescribeEventCountByThreatLevelRequest request);

    /**
     * @param request the request parameters of DescribeEventDispose  DescribeEventDisposeRequest
     * @return DescribeEventDisposeResponse
     */
    CompletableFuture<DescribeEventDisposeResponse> describeEventDispose(DescribeEventDisposeRequest request);

    /**
     * @param request the request parameters of DescribeImportedLogCount  DescribeImportedLogCountRequest
     * @return DescribeImportedLogCountResponse
     */
    CompletableFuture<DescribeImportedLogCountResponse> describeImportedLogCount(DescribeImportedLogCountRequest request);

    /**
     * @param request the request parameters of DescribeLogFields  DescribeLogFieldsRequest
     * @return DescribeLogFieldsResponse
     */
    CompletableFuture<DescribeLogFieldsResponse> describeLogFields(DescribeLogFieldsRequest request);

    /**
     * @param request the request parameters of DescribeLogSource  DescribeLogSourceRequest
     * @return DescribeLogSourceResponse
     */
    CompletableFuture<DescribeLogSourceResponse> describeLogSource(DescribeLogSourceRequest request);

    /**
     * @param request the request parameters of DescribeLogType  DescribeLogTypeRequest
     * @return DescribeLogTypeResponse
     */
    CompletableFuture<DescribeLogTypeResponse> describeLogType(DescribeLogTypeRequest request);

    /**
     * @param request the request parameters of DescribeOperators  DescribeOperatorsRequest
     * @return DescribeOperatorsResponse
     */
    CompletableFuture<DescribeOperatorsResponse> describeOperators(DescribeOperatorsRequest request);

    /**
     * @param request the request parameters of DescribeProdCount  DescribeProdCountRequest
     * @return DescribeProdCountResponse
     */
    CompletableFuture<DescribeProdCountResponse> describeProdCount(DescribeProdCountRequest request);

    /**
     * @param request the request parameters of DescribeScopeUsers  DescribeScopeUsersRequest
     * @return DescribeScopeUsersResponse
     */
    CompletableFuture<DescribeScopeUsersResponse> describeScopeUsers(DescribeScopeUsersRequest request);

    /**
     * @param request the request parameters of DescribeServiceStatus  DescribeServiceStatusRequest
     * @return DescribeServiceStatusResponse
     */
    CompletableFuture<DescribeServiceStatusResponse> describeServiceStatus(DescribeServiceStatusRequest request);

    /**
     * @param request the request parameters of DescribeStorage  DescribeStorageRequest
     * @return DescribeStorageResponse
     */
    CompletableFuture<DescribeStorageResponse> describeStorage(DescribeStorageRequest request);

    /**
     * @param request the request parameters of DescribeUserBuyStatus  DescribeUserBuyStatusRequest
     * @return DescribeUserBuyStatusResponse
     */
    CompletableFuture<DescribeUserBuyStatusResponse> describeUserBuyStatus(DescribeUserBuyStatusRequest request);

    /**
     * @param request the request parameters of DescribeUserSiemOrderStatus  DescribeUserSiemOrderStatusRequest
     * @return DescribeUserSiemOrderStatusResponse
     */
    CompletableFuture<DescribeUserSiemOrderStatusResponse> describeUserSiemOrderStatus(DescribeUserSiemOrderStatusRequest request);

    /**
     * @param request the request parameters of DescribeWafScope  DescribeWafScopeRequest
     * @return DescribeWafScopeResponse
     */
    CompletableFuture<DescribeWafScopeResponse> describeWafScope(DescribeWafScopeRequest request);

    /**
     * @param request the request parameters of DescribeWhiteRuleList  DescribeWhiteRuleListRequest
     * @return DescribeWhiteRuleListResponse
     */
    CompletableFuture<DescribeWhiteRuleListResponse> describeWhiteRuleList(DescribeWhiteRuleListRequest request);

    /**
     * @param request the request parameters of EnableAccessForCloudSiem  EnableAccessForCloudSiemRequest
     * @return EnableAccessForCloudSiemResponse
     */
    CompletableFuture<EnableAccessForCloudSiemResponse> enableAccessForCloudSiem(EnableAccessForCloudSiemRequest request);

    /**
     * <b>description</b> :
     * <p>Call this operation to grant Resource Directory authorization to Threat Detection and Response. The management account of the Resource Directory must complete the following preparations:</p>
     * <ol>
     * <li>Log on to the Resource Management console with the management account, activate Resource Directory, and create members or invite Alibaba Cloud accounts to join the Resource Directory.</li>
     * <li>Confirm that the account used to manage Threat Detection and Response has purchased the Cloud Threat Detection and Response (CTDR) service.</li>
     * <li>On the <strong>Trusted Services</strong> page of the Resource Directory, add the account as a delegated administrator for <strong>Security Center - Threat Analysis</strong>.
     * After the preparations are complete, the Resource Directory management account can call this operation to grant the authorization. You can call DescribeServiceStatus to query whether the Resource Directory has granted authorization to Threat Detection and Response. If the current account is a member of the Resource Directory but has not been added as a delegated administrator, the call returns the error code Forbidden.UserDenied.RdAccount.</li>
     * </ol>
     * 
     * @param request the request parameters of EnableServiceForCloudSiem  EnableServiceForCloudSiemRequest
     * @return EnableServiceForCloudSiemResponse
     */
    CompletableFuture<EnableServiceForCloudSiemResponse> enableServiceForCloudSiem(EnableServiceForCloudSiemRequest request);

    /**
     * @param request the request parameters of GetCapacity  GetCapacityRequest
     * @return GetCapacityResponse
     */
    CompletableFuture<GetCapacityResponse> getCapacity(GetCapacityRequest request);

    /**
     * <b>description</b> :
     * <p>The JsonConfig request parameter represents highly complex JSON configurations. To simplify this, we provide a supporting utility class with specific configuration examples. For more information, refer to <a href="https://github.com/aliyun/cloud-siem-client/blob/master/src/main/java/com/aliyun/security/cloudsiem/client/sample/JobBuilderSample.java">Demo</a>.</p>
     * 
     * @param request the request parameters of GetDataStorage  GetDataStorageRequest
     * @return GetDataStorageResponse
     */
    CompletableFuture<GetDataStorageResponse> getDataStorage(GetDataStorageRequest request);

    /**
     * <b>description</b> :
     * <p>The JsonConfig request parameter is a complex JSON configuration. We provide a supporting utility class to help with specific configuration examples. For more information, see <a href="https://github.com/aliyun/cloud-siem-client/blob/master/src/main/java/com/aliyun/security/cloudsiem/client/sample/JobBuilderSample.java">Demo</a>.</p>
     * 
     * @param request the request parameters of GetEntitiyStat  GetEntitiyStatRequest
     * @return GetEntitiyStatResponse
     */
    CompletableFuture<GetEntitiyStatResponse> getEntitiyStat(GetEntitiyStatRequest request);

    /**
     * <b>description</b> :
     * <p>调用本接口前，需要已购买威胁分析与响应日志存储容量并开通服务。购买后威胁分析与响应会在您的日志服务中自动创建专属 Project（aliyun-cloudsiem-data-&lt;阿里云账号ID&gt;-<RegionID>）和专属 Logstore（cloud_siem），本接口用于获取该存储的存储天数（Ttl）和存储地域（Region）等设置。可调用 DescribeUserBuyStatus 查询当前账号的购买情况。</p>
     * 
     * @param request the request parameters of GetStorage  GetStorageRequest
     * @return GetStorageResponse
     */
    CompletableFuture<GetStorageResponse> getStorage(GetStorageRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation to query the list of bound multi-cloud AccessKeys, complete the following prerequisites:</p>
     * <ol>
     * <li>Cloud Threat Detection and Response (CTDR) is activated.</li>
     * <li>Call the EnableAccessForCloudSiem operation to create the service-linked role AliyunServiceRoleForSasCloudSiem.</li>
     * <li>Call the AddCloudVendorAccountAK operation of Security Center to register the AccessKey credentials of third-party cloud providers such as Huawei Cloud and Tencent Cloud.</li>
     * <li>Call the BindAccount operation to bind the multi-cloud accounts corresponding to the preceding AccessKeys to CTDR. You can call the ListBindAccount operation to query the BindId of the binding record.</li>
     * </ol>
     * 
     * @param request the request parameters of ListAccountAccessId  ListAccountAccessIdRequest
     * @return ListAccountAccessIdResponse
     */
    CompletableFuture<ListAccountAccessIdResponse> listAccountAccessId(ListAccountAccessIdRequest request);

    /**
     * <b>description</b> :
     * <p>Before calling this operation to query the list of accounts by log, you must activate the Cloud Threat Detection and Response (CTDR) service. You can activate the service by calling the EnableServiceForCloudSiem operation or through the threat analysis console in Security Center. This operation is unavailable if the service is not activated.</p>
     * 
     * @param request the request parameters of ListAccountsByLog  ListAccountsByLogRequest
     * @return ListAccountsByLogResponse
     */
    CompletableFuture<ListAccountsByLogResponse> listAccountsByLog(ListAccountsByLogRequest request);

    /**
     * @param request the request parameters of ListAllProds  ListAllProdsRequest
     * @return ListAllProdsResponse
     */
    CompletableFuture<ListAllProdsResponse> listAllProds(ListAllProdsRequest request);

    /**
     * @param request the request parameters of ListAutomateResponseConfigs  ListAutomateResponseConfigsRequest
     * @return ListAutomateResponseConfigsResponse
     */
    CompletableFuture<ListAutomateResponseConfigsResponse> listAutomateResponseConfigs(ListAutomateResponseConfigsRequest request);

    /**
     * @param request the request parameters of ListBindAccount  ListBindAccountRequest
     * @return ListBindAccountResponse
     */
    CompletableFuture<ListBindAccountResponse> listBindAccount(ListBindAccountRequest request);

    /**
     * @param request the request parameters of ListBindDataSources  ListBindDataSourcesRequest
     * @return ListBindDataSourcesResponse
     */
    CompletableFuture<ListBindDataSourcesResponse> listBindDataSources(ListBindDataSourcesRequest request);

    /**
     * @param request the request parameters of ListCloudSiemCustomizeRules  ListCloudSiemCustomizeRulesRequest
     * @return ListCloudSiemCustomizeRulesResponse
     */
    CompletableFuture<ListCloudSiemCustomizeRulesResponse> listCloudSiemCustomizeRules(ListCloudSiemCustomizeRulesRequest request);

    /**
     * @param request the request parameters of ListCloudSiemPredefinedRules  ListCloudSiemPredefinedRulesRequest
     * @return ListCloudSiemPredefinedRulesResponse
     */
    CompletableFuture<ListCloudSiemPredefinedRulesResponse> listCloudSiemPredefinedRules(ListCloudSiemPredefinedRulesRequest request);

    /**
     * @param request the request parameters of ListCustomizeRuleTestResult  ListCustomizeRuleTestResultRequest
     * @return ListCustomizeRuleTestResultResponse
     */
    CompletableFuture<ListCustomizeRuleTestResultResponse> listCustomizeRuleTestResult(ListCustomizeRuleTestResultRequest request);

    /**
     * @param request the request parameters of ListDataSourceLogs  ListDataSourceLogsRequest
     * @return ListDataSourceLogsResponse
     */
    CompletableFuture<ListDataSourceLogsResponse> listDataSourceLogs(ListDataSourceLogsRequest request);

    /**
     * @param request the request parameters of ListDataSourceTypes  ListDataSourceTypesRequest
     * @return ListDataSourceTypesResponse
     */
    CompletableFuture<ListDataSourceTypesResponse> listDataSourceTypes(ListDataSourceTypesRequest request);

    /**
     * @param request the request parameters of ListDelivery  ListDeliveryRequest
     * @return ListDeliveryResponse
     */
    CompletableFuture<ListDeliveryResponse> listDelivery(ListDeliveryRequest request);

    /**
     * @param request the request parameters of ListDisposeStrategy  ListDisposeStrategyRequest
     * @return ListDisposeStrategyResponse
     */
    CompletableFuture<ListDisposeStrategyResponse> listDisposeStrategy(ListDisposeStrategyRequest request);

    /**
     * @param request the request parameters of ListEntities  ListEntitiesRequest
     * @return ListEntitiesResponse
     */
    CompletableFuture<ListEntitiesResponse> listEntities(ListEntitiesRequest request);

    /**
     * @param request the request parameters of ListImportedLogsByProd  ListImportedLogsByProdRequest
     * @return ListImportedLogsByProdResponse
     */
    CompletableFuture<ListImportedLogsByProdResponse> listImportedLogsByProd(ListImportedLogsByProdRequest request);

    /**
     * @param request the request parameters of ListProjectLogStores  ListProjectLogStoresRequest
     * @return ListProjectLogStoresResponse
     */
    CompletableFuture<ListProjectLogStoresResponse> listProjectLogStores(ListProjectLogStoresRequest request);

    /**
     * @param request the request parameters of ListRdUsers  ListRdUsersRequest
     * @return ListRdUsersResponse
     */
    CompletableFuture<ListRdUsersResponse> listRdUsers(ListRdUsersRequest request);

    /**
     * <b>description</b> :
     * <p>Before calling this operation to modify a bound cloud account, complete the following steps in order:</p>
     * <ol>
     * <li>Configure the AccessKey credentials of a third-party cloud provider (Tencent Cloud or Huawei Cloud) in Security Center (SAS).</li>
     * <li>Call the BindAccount operation to create a binding record and obtain the BindId.</li>
     * <li>Call this operation (ModifyBindAccount) with the BindId to modify the bound account.</li>
     * </ol>
     * 
     * @param request the request parameters of ModifyBindAccount  ModifyBindAccountRequest
     * @return ModifyBindAccountResponse
     */
    CompletableFuture<ModifyBindAccountResponse> modifyBindAccount(ModifyBindAccountRequest request);

    /**
     * <b>description</b> :
     * <p>Before calling this operation to update a data source, complete the following prerequisites in sequence:</p>
     * <ol>
     * <li>Purchase and activate Cloud Threat Detection and Response (CTDR).</li>
     * <li>Call the EnableAccessForCloudSiem operation to create the service-linked role AliyunServiceRoleForSasCloudSiem.</li>
     * <li>Call the AddCloudVendorAccountAK operation of Security Center to register the AccessKey credentials of the third-party cloud provider.</li>
     * <li>Call the BindAccount operation to bind the third-party cloud account.</li>
     * <li>Call the AddDataSource operation to create a data source instance and obtain the data source ID (DataSourceInstanceId), and then call this operation to update the data source.</li>
     * </ol>
     * 
     * @param request the request parameters of ModifyDataSource  ModifyDataSourceRequest
     * @return ModifyDataSourceResponse
     */
    CompletableFuture<ModifyDataSourceResponse> modifyDataSource(ModifyDataSourceRequest request);

    /**
     * @param request the request parameters of ModifyDataSourceLog  ModifyDataSourceLogRequest
     * @return ModifyDataSourceLogResponse
     */
    CompletableFuture<ModifyDataSourceLogResponse> modifyDataSourceLog(ModifyDataSourceLogRequest request);

    /**
     * @param request the request parameters of OpenDelivery  OpenDeliveryRequest
     * @return OpenDeliveryResponse
     */
    CompletableFuture<OpenDeliveryResponse> openDelivery(OpenDeliveryRequest request);

    /**
     * @param request the request parameters of PostAutomateResponseConfig  PostAutomateResponseConfigRequest
     * @return PostAutomateResponseConfigResponse
     */
    CompletableFuture<PostAutomateResponseConfigResponse> postAutomateResponseConfig(PostAutomateResponseConfigRequest request);

    /**
     * @param request the request parameters of PostCustomizeRule  PostCustomizeRuleRequest
     * @return PostCustomizeRuleResponse
     */
    CompletableFuture<PostCustomizeRuleResponse> postCustomizeRule(PostCustomizeRuleRequest request);

    /**
     * @param request the request parameters of PostCustomizeRuleTest  PostCustomizeRuleTestRequest
     * @return PostCustomizeRuleTestResponse
     */
    CompletableFuture<PostCustomizeRuleTestResponse> postCustomizeRuleTest(PostCustomizeRuleTestRequest request);

    /**
     * @param request the request parameters of PostEventDisposeAndWhiteruleList  PostEventDisposeAndWhiteruleListRequest
     * @return PostEventDisposeAndWhiteruleListResponse
     */
    CompletableFuture<PostEventDisposeAndWhiteruleListResponse> postEventDisposeAndWhiteruleList(PostEventDisposeAndWhiteruleListRequest request);

    /**
     * @param request the request parameters of PostEventWhiteruleList  PostEventWhiteruleListRequest
     * @return PostEventWhiteruleListResponse
     */
    CompletableFuture<PostEventWhiteruleListResponse> postEventWhiteruleList(PostEventWhiteruleListRequest request);

    /**
     * @param request the request parameters of PostFinishCustomizeRuleTest  PostFinishCustomizeRuleTestRequest
     * @return PostFinishCustomizeRuleTestResponse
     */
    CompletableFuture<PostFinishCustomizeRuleTestResponse> postFinishCustomizeRuleTest(PostFinishCustomizeRuleTestRequest request);

    /**
     * @param request the request parameters of PostRuleStatusChange  PostRuleStatusChangeRequest
     * @return PostRuleStatusChangeResponse
     */
    CompletableFuture<PostRuleStatusChangeResponse> postRuleStatusChange(PostRuleStatusChangeRequest request);

    /**
     * @param request the request parameters of RestoreCapacity  RestoreCapacityRequest
     * @return RestoreCapacityResponse
     */
    CompletableFuture<RestoreCapacityResponse> restoreCapacity(RestoreCapacityRequest request);

    /**
     * @param request the request parameters of SetStorage  SetStorageRequest
     * @return SetStorageResponse
     */
    CompletableFuture<SetStorageResponse> setStorage(SetStorageRequest request);

    /**
     * @param request the request parameters of SubmitImportLogTasks  SubmitImportLogTasksRequest
     * @return SubmitImportLogTasksResponse
     */
    CompletableFuture<SubmitImportLogTasksResponse> submitImportLogTasks(SubmitImportLogTasksRequest request);

    /**
     * @param request the request parameters of UpdateAutomateResponseConfigStatus  UpdateAutomateResponseConfigStatusRequest
     * @return UpdateAutomateResponseConfigStatusResponse
     */
    CompletableFuture<UpdateAutomateResponseConfigStatusResponse> updateAutomateResponseConfigStatus(UpdateAutomateResponseConfigStatusRequest request);

    /**
     * @param request the request parameters of UpdateWhiteRuleList  UpdateWhiteRuleListRequest
     * @return UpdateWhiteRuleListResponse
     */
    CompletableFuture<UpdateWhiteRuleListResponse> updateWhiteRuleList(UpdateWhiteRuleListRequest request);

}
