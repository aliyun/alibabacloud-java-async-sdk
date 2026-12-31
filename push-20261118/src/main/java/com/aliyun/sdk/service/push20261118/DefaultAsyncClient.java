// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.push20261118;

import com.aliyun.core.http.*;
import com.aliyun.sdk.service.push20261118.models.*;
import darabonba.core.utils.*;
import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;

import java.util.concurrent.CompletableFuture;


/**
 * <p>Main client.</p>
 */
public final class DefaultAsyncClient implements AsyncClient {

    protected final String product;
    protected final String version;
    protected final String endpointRule;
    protected final java.util.Map<String, String> endpointMap;
    protected final TeaRequest REQUEST;
    protected final TeaAsyncHandler handler;

    protected DefaultAsyncClient(ClientConfiguration configuration) {
        this.handler = new TeaAsyncHandler(configuration);
        this.product = "Push";
        this.version = "2026-11-18";
        this.endpointRule = "regional";
        this.endpointMap = CommonUtil.buildMap(
            new TeaPair("ap-northeast-1", "cloudpush.aliyuncs.com"),
            new TeaPair("ap-northeast-2-pop", "cloudpush.aliyuncs.com"),
            new TeaPair("ap-south-1", "cloudpush.aliyuncs.com"),
            new TeaPair("ap-southeast-1", "cloudpush.aliyuncs.com"),
            new TeaPair("ap-southeast-2", "cloudpush.aliyuncs.com"),
            new TeaPair("ap-southeast-3", "cloudpush.aliyuncs.com"),
            new TeaPair("ap-southeast-5", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-beijing", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-beijing-finance-1", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-beijing-finance-pop", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-beijing-gov-1", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-beijing-nu16-b01", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-chengdu", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-edge-1", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-fujian", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-haidian-cm12-c01", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hangzhou", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hangzhou-bj-b01", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hangzhou-finance", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-prod-1", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-1", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-2", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-3", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hangzhou-test-306", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hongkong", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hongkong-finance-pop", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-huhehaote", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-north-2-gov-1", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-qingdao", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-qingdao-nebula", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shanghai", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shanghai-et15-b01", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shanghai-et2-b01", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shanghai-finance-1", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shanghai-inner", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shanghai-internal-test-1", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shenzhen", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shenzhen-finance-1", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shenzhen-inner", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shenzhen-st4-d01", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shenzhen-su18-b01", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-wuhan", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-yushanfang", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-zhangbei-na61-b01", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-zhangjiakou", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-zhangjiakou-na62-a01", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-zhengzhou-nebula-1", "cloudpush.aliyuncs.com"),
            new TeaPair("eu-central-1", "cloudpush.aliyuncs.com"),
            new TeaPair("eu-west-1", "cloudpush.aliyuncs.com"),
            new TeaPair("eu-west-1-oxs", "cloudpush.aliyuncs.com"),
            new TeaPair("me-east-1", "cloudpush.aliyuncs.com"),
            new TeaPair("rus-west-1-pop", "cloudpush.aliyuncs.com"),
            new TeaPair("us-east-1", "cloudpush.aliyuncs.com"),
            new TeaPair("us-west-1", "cloudpush.aliyuncs.com")
        );
        this.REQUEST = TeaRequest.create().setProduct(product).setEndpointRule(endpointRule).setEndpointMap(endpointMap).setVersion(version);
    }

    @Override
    public void close() {
        this.handler.close();
    }

    /**
     * <b>description</b> :
     * <p>将指定标签（Tag）绑定到目标设备，便于后续在 <code>PushV2</code> 中按标签条件圈选人群发送推送。</p>
     * <ul>
     * <li><strong>国际地域重要约束</strong>：<code>KeyType</code> 当前<strong>仅支持 <code>DEVICE</code></strong>（按设备维度绑定）；传入 <code>ACCOUNT</code> 将返回 <code>InvalidKeyType.Format</code>，传入 <code>ALIAS</code> 将返回 <code>RegionUnsupported</code>。</li>
     * <li>单次请求 <code>ClientKey</code> 最多传入 <strong>1,000</strong> 个设备 ID，<code>TagName</code> 最多传入 <strong>100</strong> 个标签（单个标签长度不超过 128 个字符）。</li>
     * <li>单个设备最多绑定 <strong>128</strong> 个标签，单个应用最多创建 <strong>10,000</strong> 个活跃标签；重复绑定相同标签时系统自动幂等去重。</li>
     * <li>若目标标签刚通过 <code>RemoveTag</code> 发起删除且仍处于异步清理冷却期，重新绑定该同名标签将返回 <code>TagInDeleting</code>（HTTP 405）。</li>
     * </ul>
     * 
     * @param request the request parameters of BindTag  BindTagRequest
     * @return BindTagResponse
     */
    @Override
    public CompletableFuture<BindTagResponse> bindTag(BindTagRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("BindTag").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(BindTagResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<BindTagResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>用于取消通过 <code>PushV2</code> 或 <code>MassPushV2</code> 创建且尚未开始下发的定时推送任务（<code>SCHEDULED</code>），也可用于终止进行中的持续推送任务（<code>CONTINUOUS_OPEN</code>）。</p>
     * <ul>
     * <li>本接口适用于国际地域（<code>Version=2026-11-18</code>，仅支持 HTTPS），需传入与创建任务时一致的 <code>AppKey</code> 与 <code>MessageId</code>。</li>
     * <li>仅当任务处于可取消状态时操作生效，并同步释放关联配额预留；若任务已开始下发、已完成或已取消，接口将返回 <code>TaskNotCancellable</code>（HTTP 409）。</li>
     * </ul>
     * 
     * @param request the request parameters of CancelPush  CancelPushRequest
     * @return CancelPushResponse
     */
    @Override
    public CompletableFuture<CancelPushResponse> cancelPush(CancelPushRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CancelPush").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CancelPushResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CancelPushResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>查询指定应用（<code>AppKey</code>）在国际地域的 Android 厂商通道与 iOS APNs 凭据配置及有效期状态。</p>
     * <ul>
     * <li><strong>国际地域 <code>Status</code> 枚举说明</strong>：<code>ProductionCertInfo.Status</code> 与 <code>DevelopmentCertInfo.Status</code> 返回 <code>ACTIVE</code>（生效中）、<code>EXPIRED</code>（已过期）、<code>INACTIVE</code>（未启用）或 <code>UNCONFIGURED</code>（未配置），请勿仅按 <code>ExipreTime</code> 大小判断证书是否可用。</li>
     * <li>当使用 APNs P8 鉴权密钥或未配置证书时，<code>ExipreTime</code> 返回 <code>0</code>；使用 P12 证书时返回 Unix 毫秒级时间戳（单位：ms）。</li>
     * <li><code>Android</code> 字段仅反映国际地域支持的厂商通道（FCM、华为、荣耀、OPPO）是否已配置可用凭据。</li>
     * </ul>
     * 
     * @param request the request parameters of CheckCertificate  CheckCertificateRequest
     * @return CheckCertificateResponse
     */
    @Override
    public CompletableFuture<CheckCertificateResponse> checkCertificate(CheckCertificateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CheckCertificate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CheckCertificateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CheckCertificateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>用于批量检查指定设备 ID 列表在当前应用（<code>AppKey</code>）中的注册与可用状态，便于业务侧排查无效或未注册设备。</p>
     * <ul>
     * <li>单次请求 <code>DeviceIds</code> 以英文逗号分隔，最多支持校验 <strong>1,000</strong> 个设备 ID。</li>
     * <li>仅校验当前地域（<code>ap-southeast-1</code>）该应用下的 Android 与 iOS 设备注册记录。</li>
     * </ul>
     * 
     * @param request the request parameters of CheckDevices  CheckDevicesRequest
     * @return CheckDevicesResponse
     */
    @Override
    public CompletableFuture<CheckDevicesResponse> checkDevices(CheckDevicesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CheckDevices").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CheckDevicesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CheckDevicesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>查询指定应用（<code>AppKey</code>）下已创建的全部活跃标签名称列表。</p>
     * <ul>
     * <li>国际地域（<code>2026-11-18</code>）默认最多返回 <strong>10,000</strong> 条标签记录，按标签名称字典序排列。</li>
     * <li>返回结果会自动过滤已调用 <code>RemoveTag</code> 处于异步删除中（<code>DELETING</code>）的标签以及系统内部保留标签。</li>
     * </ul>
     * 
     * @param request the request parameters of ListTags  ListTagsRequest
     * @return ListTagsResponse
     */
    @Override
    public CompletableFuture<ListTagsResponse> listTags(ListTagsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListTags").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListTagsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListTagsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p><em>请确保在使用该接口前，已充分了解 EMAS 移动推送产品的<a href="https://help.aliyun.com/document_detail/434638.html">收费方式和价格</a>。</em>*
     * 在短时间内需要向大量不同设备或账号分别发送差异化内容的业务场景下，直接循环单推容易触发 QPS 限流。本接口支持单次最多传入 <strong>100</strong> 个独立的 <code>PushTask</code> 推送任务，按顺序返回对应的 <code>MessageIds</code> 列表。</p>
     * <ul>
     * <li>本接口适用于国际地域（新加坡 <code>ap-southeast-1</code>，API 版本 <code>2026-11-18</code>，仅支持 HTTPS），继承 <code>PushV2</code> 的全部国际地域能力与通道约束。</li>
     * <li><code>PushTasks</code> 中每条任务的 <code>Action</code> 仅支持 <code>PUSH_IMMEDIATELY</code>（立即推送）与 <code>SCHEDULED_PUSH</code>（定时推送）。</li>
     * <li>每条任务的 <code>Target.Type</code> 仅支持 <code>DEVICE</code> 与 <code>ACCOUNT</code>（国际地域默认关闭 <code>ALIAS</code>，不支持 <code>TAG</code>/<code>ALL</code>/<code>FILE</code> 及短信补发 <code>Options.Sms</code>）。</li>
     * </ul>
     * 
     * @param request the request parameters of MassPushV2  MassPushV2Request
     * @return MassPushV2Response
     */
    @Override
    public CompletableFuture<MassPushV2Response> massPushV2(MassPushV2Request request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("MassPushV2").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(MassPushV2Response.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<MassPushV2Response> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p><em>请确保在使用该接口前，已充分了解 EMAS 移动推送产品的<a href="https://help.aliyun.com/document_detail/434638.html">收费方式和价格</a>。</em>*
     * 本接口适用于国际地域（新加坡 <code>ap-southeast-1</code>，API 版本 <code>2026-11-18</code>，接入点 <code>emaspush.ap-southeast-1.aliyuncs.com</code>，仅支持 HTTPS 协议），支持 <strong>Android</strong> 与 <strong>iOS</strong> 平台推送（暂不支持 HarmonyOS）。</p>
     * <ul>
     * <li>应用按创建时所属地域严格隔离，调用时需传入归属于当前地域的 <code>AppKey</code>，跨地域调用将返回 <code>AppRegionMismatch</code>。</li>
     * <li>Android 厂商通道支持 FCM、华为、荣耀与 OPPO（暂不支持小米、vivo、魅族及 Android ACCS 通道）；iOS 支持 APNs（P8/P12）与自有长连（ELS）。</li>
     * <li>国际地域暂不支持短信补发（<code>Options.Sms</code>）、别名推送（<code>Target.Type=ALIAS</code>）及纯 <code>NOT</code> 标签表达式，传入将返回 <code>RegionUnsupported</code> 或参数校验错误。</li>
     * <li>纯 FCM 透传消息载荷（<code>Title</code> + <code>Body</code> JSON）上限为 2,800 字节；全量/标签广播任务默认间隔 1 秒流控，超限返回 <code>Throttling.User</code>。</li>
     * </ul>
     * 
     * @param request the request parameters of PushV2  PushV2Request
     * @return PushV2Response
     */
    @Override
    public CompletableFuture<PushV2Response> pushV2(PushV2Request request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("PushV2").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(PushV2Response.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<PushV2Response> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>查询单个已注册设备在当前应用（<code>AppKey</code>）下的详细信息，包括平台类型、推送开关、长连接在线态、绑定账号、标签及最近活跃时间。</p>
     * <ul>
     * <li><code>DeviceType</code> 返回全大写平台标识（<code>ANDROID</code> 或 <code>IOS</code>），国际地域不包含 HarmonyOS 设备。</li>
     * <li><code>DeviceToken</code> 返回当前主活跃通道地址并强制进行安全脱敏展示。</li>
     * <li>国际地域暂不支持手机号绑定与别名（Alias）能力，<code>PhoneNumber</code> 与 <code>Alias</code> 默认返回空字符串；<code>LastOnlineTime</code> 采用 ISO 8601 UTC 格式。</li>
     * </ul>
     * 
     * @param request the request parameters of QueryDeviceInfo  QueryDeviceInfoRequest
     * @return QueryDeviceInfoResponse
     */
    @Override
    public CompletableFuture<QueryDeviceInfoResponse> queryDeviceInfo(QueryDeviceInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryDeviceInfo").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryDeviceInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryDeviceInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>查询应用维度的每日新增设备数（<code>NEW</code>）或累计设备总数（<code>TOTAL</code>）统计数据。</p>
     * <ul>
     * <li><strong>统计时区与周期限制</strong>：国际地域统一按 <strong>UTC（零时区）</strong> 切日，仅支持按天返回；<code>StartTime</code> 与 <code>EndTime</code> 均采用 ISO 8601 UTC 格式（<code>YYYY-MM-DDThh:mm:ssZ</code>），查询跨度最长不超过 <strong>31 天</strong>，且 <code>StartTime</code> 不可晚于 <code>EndTime</code> 或当前时间。</li>
     * <li><code>DeviceType</code> 支持 <code>ALL</code>、<code>ANDROID</code>、<code>iOS</code>（国际地域不包含 HarmonyOS 数据），不传默认 <code>ALL</code>。</li>
     * </ul>
     * 
     * @param request the request parameters of QueryDeviceStat  QueryDeviceStatRequest
     * @return QueryDeviceStatResponse
     */
    @Override
    public CompletableFuture<QueryDeviceStatResponse> queryDeviceStat(QueryDeviceStatRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryDeviceStat").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryDeviceStatResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryDeviceStatResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>查询指定业务账号（<code>Account</code>）在当前应用（<code>AppKey</code>）下已绑定的全部有效设备 ID 列表。</p>
     * <ul>
     * <li><code>Account</code> 参数按 UTF-8 编码强校验，最大长度不超过 <strong>64 字节</strong>。</li>
     * <li>查询直接回查当前地域设备主表，返回结果按 <code>DeviceId</code> 升序排列。</li>
     * </ul>
     * 
     * @param request the request parameters of QueryDevicesByAccount  QueryDevicesByAccountRequest
     * @return QueryDevicesByAccountResponse
     */
    @Override
    public CompletableFuture<QueryDevicesByAccountResponse> queryDevicesByAccount(QueryDevicesByAccountRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryDevicesByAccount").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryDevicesByAccountResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryDevicesByAccountResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>分页查询指定应用（<code>AppKey</code>）的历史推送任务记录，支持按消息类型、目标类型、触发来源与标题/正文关键字组合筛选。</p>
     * <ul>
     * <li><code>StartTime</code> 与 <code>EndTime</code> 为必填项，时间跨度不超过 <strong>31 天</strong>，底层记录默认保留约 <strong>30 天</strong>；所有返回时间字段（<code>PushTime</code>）均采用 ISO 8601 UTC 格式。</li>
     * <li>建议使用 <code>PageSize</code>（1~100，默认 20）配合 <code>NextToken</code> 游标翻页（兼容传统 <code>Page</code> 页码翻页）。</li>
     * <li>国际地域不包含 HarmonyOS 及 <code>ALIAS</code> 类型的历史推送记录。</li>
     * </ul>
     * 
     * @param request the request parameters of QueryPushRecords  QueryPushRecordsRequest
     * @return QueryPushRecordsResponse
     */
    @Override
    public CompletableFuture<QueryPushRecordsResponse> queryPushRecords(QueryPushRecordsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryPushRecords").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryPushRecordsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryPushRecordsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>查询指定应用（<code>AppKey</code>）按天聚合的推送全链路统计数据（受理数、送出数、到达数、打开数、清除数）。</p>
     * <ul>
     * <li><strong>国际地域说明</strong>：<code>Granularity</code> 当前仅支持 <code>DAY</code>（按天统计，T+1 生效），统一按 <strong>UTC（零时区）</strong> 切日；查询跨度不超过 <strong>31 天</strong>。</li>
     * <li>国际地域暂不支持短信补发功能，返回结果中的 5 个 <code>Sms*</code> 短信统计字段恒为空值（<code>null</code>）。</li>
     * </ul>
     * 
     * @param request the request parameters of QueryPushStatByApp  QueryPushStatByAppRequest
     * @return QueryPushStatByAppResponse
     */
    @Override
    public CompletableFuture<QueryPushStatByAppResponse> queryPushStatByApp(QueryPushStatByAppRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryPushStatByApp").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryPushStatByAppResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryPushStatByAppResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>查询单条推送消息（<code>MessageId</code>）在全生命周期各阶段的汇总统计计数。</p>
     * <ul>
     * <li><strong>数据窗口说明</strong>：默认返回 T+1 离线权威统计数据，保留窗口为近 <strong>14 天</strong>（UTC 今日前 14 天至昨日）；当日新发送尚未完成 T+1 汇总前可能返回空列表。</li>
     * <li>国际地域暂不支持短信补发，返回结果中的 5 个 <code>Sms*</code> 字段恒为空值（<code>null</code>）。</li>
     * </ul>
     * 
     * @param request the request parameters of QueryPushStatByMsg  QueryPushStatByMsgRequest
     * @return QueryPushStatByMsgResponse
     */
    @Override
    public CompletableFuture<QueryPushStatByMsgResponse> queryPushStatByMsg(QueryPushStatByMsgRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryPushStatByMsg").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryPushStatByMsgResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryPushStatByMsgResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>查询单个设备在当前移动推送应用下已绑定的标签列表，自动过滤正在删除中的标签。</p>
     * <ul>
     * <li><strong>国际地域重要约束</strong>：<code>KeyType</code> 当前<strong>仅支持 <code>DEVICE</code></strong>；传入 <code>ACCOUNT</code> 将返回 <code>InvalidKeyType.Format</code>，传入 <code>ALIAS</code> 将返回 <code>RegionUnsupported</code>。</li>
     * <li>每次查询仅支持传入单个设备 ID（<code>ClientKey</code>）。</li>
     * </ul>
     * 
     * @param request the request parameters of QueryTags  QueryTagsRequest
     * @return QueryTagsResponse
     */
    @Override
    public CompletableFuture<QueryTagsResponse> queryTags(QueryTagsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryTags").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryTagsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryTagsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>查询应用维度的去重活跃设备统计数据（T+1 预计算口径，用于账单与活跃规模核对）。</p>
     * <ul>
     * <li><strong>统计时区与周期限制</strong>：国际地域统一按 <strong>UTC（零时区）</strong> 切日；按 <code>DAY</code> 查询时间跨度不超过 <strong>31 天</strong>，按 <code>MONTH</code> 查询跨度不超过 <strong>366 天</strong>（超限分别返回 <code>InvalidPeriod.ExceedMonth</code> / <code>InvalidPeriod.ExceedYear</code>）。</li>
     * <li><code>Granularity</code> 区分大小写，仅支持 <code>DAY</code> 或 <code>MONTH</code>，传入其他值返回 <code>Invalid.Parameter</code>（HTTP 400）。</li>
     * </ul>
     * 
     * @param request the request parameters of QueryUniqueDeviceStat  QueryUniqueDeviceStatRequest
     * @return QueryUniqueDeviceStatResponse
     */
    @Override
    public CompletableFuture<QueryUniqueDeviceStatResponse> queryUniqueDeviceStat(QueryUniqueDeviceStatRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("QueryUniqueDeviceStat").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QueryUniqueDeviceStatResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QueryUniqueDeviceStatResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>删除当前应用（<code>AppKey</code>）下的指定标签名称。</p>
     * <ul>
     * <li>调用成功后标签会立即标记为删除中（<code>DELETING</code>），后台将异步清理所有设备的该标签绑定关系，耗时取决于该标签绑定的设备规模。</li>
     * <li><strong>删除冷却期提示</strong>：在后台异步清理完成前，请勿重新绑定或重建同名标签；冷却期内调用 <code>BindTag</code> 绑定同名标签将返回 <code>TagInDeleting</code>（HTTP 405）。建议同一应用删除并重建同名标签至少间隔 5 分钟以上。</li>
     * </ul>
     * 
     * @param request the request parameters of RemoveTag  RemoveTagRequest
     * @return RemoveTagResponse
     */
    @Override
    public CompletableFuture<RemoveTagResponse> removeTag(RemoveTagRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("RemoveTag").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RemoveTagResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RemoveTagResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>用于解除一个或多个设备与指定标签的绑定关系，解绑后设备不再命中该标签的后续推送。</p>
     * <ul>
     * <li><strong>国际地域重要约束</strong>：<code>KeyType</code> 当前<strong>仅支持 <code>DEVICE</code></strong>；传入 <code>ACCOUNT</code> 将返回 <code>InvalidKeyType.Format</code>，传入 <code>ALIAS</code> 将返回 <code>RegionUnsupported</code>。</li>
     * <li>单次请求 <code>ClientKey</code> 最多支持 <strong>1,000</strong> 个设备 ID，<code>TagName</code> 最多支持 <strong>100</strong> 个标签，单个标签长度不超过 128 个字符。</li>
     * <li>解绑操作仅移除设备与标签的关联关系，不会删除应用维度的标签定义；如需彻底删除标签请调用 <code>RemoveTag</code>。</li>
     * </ul>
     * 
     * @param request the request parameters of UnbindTag  UnbindTagRequest
     * @return UnbindTagResponse
     */
    @Override
    public CompletableFuture<UnbindTagResponse> unbindTag(UnbindTagRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UnbindTag").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UnbindTagResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UnbindTagResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

}
