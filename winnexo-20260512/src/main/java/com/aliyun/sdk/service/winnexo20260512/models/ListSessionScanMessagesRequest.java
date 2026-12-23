// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.winnexo20260512.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link ListSessionScanMessagesRequest} extends {@link RequestModel}
 *
 * <p>ListSessionScanMessagesRequest</p>
 */
public class ListSessionScanMessagesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("appToken")
    private String appToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("beforeFailedGenerationId")
    private String beforeFailedGenerationId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("beforeMessageId")
    private String beforeMessageId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserCode")
    private String opsUserCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserId")
    private String opsUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("taskKey")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private ListSessionScanMessagesRequest(Builder builder) {
        super(builder);
        this.appToken = builder.appToken;
        this.beforeFailedGenerationId = builder.beforeFailedGenerationId;
        this.beforeMessageId = builder.beforeMessageId;
        this.opsUserCode = builder.opsUserCode;
        this.opsUserId = builder.opsUserId;
        this.pageSize = builder.pageSize;
        this.taskKey = builder.taskKey;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSessionScanMessagesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appToken
     */
    public String getAppToken() {
        return this.appToken;
    }

    /**
     * @return beforeFailedGenerationId
     */
    public String getBeforeFailedGenerationId() {
        return this.beforeFailedGenerationId;
    }

    /**
     * @return beforeMessageId
     */
    public String getBeforeMessageId() {
        return this.beforeMessageId;
    }

    /**
     * @return opsUserCode
     */
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    /**
     * @return opsUserId
     */
    public String getOpsUserId() {
        return this.opsUserId;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return taskKey
     */
    public String getTaskKey() {
        return this.taskKey;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    public static final class Builder extends Request.Builder<ListSessionScanMessagesRequest, Builder> {
        private String appToken; 
        private String beforeFailedGenerationId; 
        private String beforeMessageId; 
        private String opsUserCode; 
        private String opsUserId; 
        private Integer pageSize; 
        private String taskKey; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(ListSessionScanMessagesRequest request) {
            super(request);
            this.appToken = request.appToken;
            this.beforeFailedGenerationId = request.beforeFailedGenerationId;
            this.beforeMessageId = request.beforeMessageId;
            this.opsUserCode = request.opsUserCode;
            this.opsUserId = request.opsUserId;
            this.pageSize = request.pageSize;
            this.taskKey = request.taskKey;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The platform application token issued by the console. If specified, the operation is executed as the user identified by opsUserId or opsUserCode.</p>
         * 
         * <strong>example:</strong>
         * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
         */
        public Builder appToken(String appToken) {
            this.putQueryParameter("appToken", appToken);
            this.appToken = appToken;
            return this;
        }

        /**
         * <p>The pagination cursor for unaccepted turns. Set this parameter to the nextBeforeFailedGenerationId value returned from the previous page. Omit this parameter for the first query.</p>
         * 
         * <strong>example:</strong>
         * <p>gen-03</p>
         */
        public Builder beforeFailedGenerationId(String beforeFailedGenerationId) {
            this.putQueryParameter("beforeFailedGenerationId", beforeFailedGenerationId);
            this.beforeFailedGenerationId = beforeFailedGenerationId;
            return this;
        }

        /**
         * <p>The pagination cursor for messages. Set this parameter to the nextBeforeMessageId value returned from the previous page. Omit this parameter for the first query.</p>
         * 
         * <strong>example:</strong>
         * <p>msg-21</p>
         */
        public Builder beforeMessageId(String beforeMessageId) {
            this.putQueryParameter("beforeMessageId", beforeMessageId);
            this.beforeMessageId = beforeMessageId;
            return this;
        }

        /**
         * <p>The proxy user identifier value, which corresponds to the identifier configured in the application credentials, such as winnexo_uid, source_uid, or user attribute code. You must specify either this parameter or opsUserId. If both are specified, opsUserId takes precedence.</p>
         * 
         * <strong>example:</strong>
         * <p>alice</p>
         */
        public Builder opsUserCode(String opsUserCode) {
            this.putQueryParameter("opsUserCode", opsUserCode);
            this.opsUserCode = opsUserCode;
            return this;
        }

        /**
         * <p>The proxy user identifier value, which corresponds to the identifier configured in the application credentials, such as winnexo_uid, source_uid, or user attribute code. You must specify either this parameter or opsUserCode. If both are specified, opsUserId takes precedence.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        public Builder opsUserId(String opsUserId) {
            this.putQueryParameter("opsUserId", opsUserId);
            this.opsUserId = opsUserId;
            return this;
        }

        /**
         * <p>The number of entries per page. Valid values: 1 to 100. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("pageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The execution ID of a scan, which is returned by the run operation or the execution record list.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SCAN-20261214-0123456789ab</p>
         */
        public Builder taskKey(String taskKey) {
            this.putQueryParameter("taskKey", taskKey);
            this.taskKey = taskKey;
            return this;
        }

        /**
         * <p>The tenant ID. This is a common parameter. If not specified, the default tenant of the caller is used.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        @Override
        public ListSessionScanMessagesRequest build() {
            return new ListSessionScanMessagesRequest(this);
        } 

    } 

}
