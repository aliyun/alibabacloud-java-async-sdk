// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link ModifyWebLockProcessStatusRequest} extends {@link RequestModel}
 *
 * <p>ModifyWebLockProcessStatusRequest</p>
 */
public class ModifyWebLockProcessStatusRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DealAll")
    private Integer dealAll;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OperateInfo")
    private String operateInfo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProcessPath")
    private java.util.List<String> processPath;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private Integer status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Uuid")
    private String uuid;

    private ModifyWebLockProcessStatusRequest(Builder builder) {
        super(builder);
        this.dealAll = builder.dealAll;
        this.operateInfo = builder.operateInfo;
        this.processPath = builder.processPath;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.status = builder.status;
        this.uuid = builder.uuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyWebLockProcessStatusRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dealAll
     */
    public Integer getDealAll() {
        return this.dealAll;
    }

    /**
     * @return operateInfo
     */
    public String getOperateInfo() {
        return this.operateInfo;
    }

    /**
     * @return processPath
     */
    public java.util.List<String> getProcessPath() {
        return this.processPath;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return status
     */
    public Integer getStatus() {
        return this.status;
    }

    /**
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    public static final class Builder extends Request.Builder<ModifyWebLockProcessStatusRequest, Builder> {
        private Integer dealAll; 
        private String operateInfo; 
        private java.util.List<String> processPath; 
        private Long resourceDirectoryAccountId; 
        private Integer status; 
        private String uuid; 

        private Builder() {
            super();
        } 

        private Builder(ModifyWebLockProcessStatusRequest request) {
            super(request);
            this.dealAll = request.dealAll;
            this.operateInfo = request.operateInfo;
            this.processPath = request.processPath;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.status = request.status;
            this.uuid = request.uuid;
        } 

        /**
         * <p>Specifies whether to simultaneously process servers that run the same process. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: No.</li>
         * <li><strong>1</strong>: Yes.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder dealAll(Integer dealAll) {
            this.putQueryParameter("DealAll", dealAll);
            this.dealAll = dealAll;
            return this;
        }

        /**
         * <p>The operation parameters passed when you set the status of tamper-proofing processes in batches. The parameters are passed in JSON format.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;processPath&quot;:&quot;/etc/test1&quot;,&quot;uuid&quot;:&quot;0c1714dc-f7a3-4265-8364-7aa3fce8****&quot;},{&quot;processPath&quot;:&quot;/etc/test2&quot;,&quot;uuid&quot;:&quot;1cc45e7d-7698-4b2c-89d8-e8cba407****&quot;}]</p>
         */
        public Builder operateInfo(String operateInfo) {
            this.putQueryParameter("OperateInfo", operateInfo);
            this.operateInfo = operateInfo;
            return this;
        }

        /**
         * <p>The list of process paths.</p>
         */
        public Builder processPath(java.util.List<String> processPath) {
            this.putQueryParameter("ProcessPath", processPath);
            this.processPath = processPath;
            return this;
        }

        /**
         * <p>The ID of the member account in the resource directory (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The status of the tamper-proofing process. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Remove from the whitelist.</li>
         * <li><strong>1</strong>: Add to the whitelist.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder status(Integer status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The UUID of the server for which you want to set the tamper-proofing process status. This parameter is required. If this parameter is not provided, the service returns HTTP 400, error code -101, and the error message &quot;illegal parameter, param is uuid&quot;.</p>
         * 
         * <strong>example:</strong>
         * <p>bc8510e7-7327-4030-b75c-956e434d****</p>
         */
        public Builder uuid(String uuid) {
            this.putQueryParameter("Uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        @Override
        public ModifyWebLockProcessStatusRequest build() {
            return new ModifyWebLockProcessStatusRequest(this);
        } 

    } 

}
