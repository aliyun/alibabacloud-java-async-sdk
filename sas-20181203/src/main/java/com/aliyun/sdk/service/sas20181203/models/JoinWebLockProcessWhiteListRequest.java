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
 * {@link JoinWebLockProcessWhiteListRequest} extends {@link RequestModel}
 *
 * <p>JoinWebLockProcessWhiteListRequest</p>
 */
public class JoinWebLockProcessWhiteListRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProcessPaths")
    private java.util.List<String> processPaths;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Uuids")
    private String uuids;

    private JoinWebLockProcessWhiteListRequest(Builder builder) {
        super(builder);
        this.processPaths = builder.processPaths;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.uuids = builder.uuids;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static JoinWebLockProcessWhiteListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return processPaths
     */
    public java.util.List<String> getProcessPaths() {
        return this.processPaths;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return uuids
     */
    public String getUuids() {
        return this.uuids;
    }

    public static final class Builder extends Request.Builder<JoinWebLockProcessWhiteListRequest, Builder> {
        private java.util.List<String> processPaths; 
        private Long resourceDirectoryAccountId; 
        private String uuids; 

        private Builder() {
            super();
        } 

        private Builder(JoinWebLockProcessWhiteListRequest request) {
            super(request);
            this.processPaths = request.processPaths;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.uuids = request.uuids;
        } 

        /**
         * <p>The list of process paths.</p>
         * <p>This parameter is required. If it is not provided, the service returns HTTP 400, error code -101, and the error message &quot;illegal parameter, param is processPath&quot;.</p>
         * <p>Note: The required flag in the schema is set to false, which is inconsistent with the actual behavior. You must provide this parameter when you call the operation.</p>
         */
        public Builder processPaths(java.util.List<String> processPaths) {
            this.putQueryParameter("ProcessPaths", processPaths);
            this.processPaths = processPaths;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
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
         * <p>The UUIDs of the servers to be added to the tamper-proofing process whitelist. Separate multiple UUIDs with commas (,).</p>
         * <p>This parameter is required. If it is not provided, the service returns HTTP 400, error code -101, and the error message &quot;illegal parameter, param is uuids&quot;.</p>
         * <p>Note: The required flag in the schema is set to false, which is inconsistent with the actual behavior. You must provide this parameter when you call the operation.</p>
         * 
         * <strong>example:</strong>
         * <p>0c1714dc-f7a3-4265-8364-7aa3fce8****,1cc45e7d-7698-4b2c-89d8-e8cba407****</p>
         */
        public Builder uuids(String uuids) {
            this.putQueryParameter("Uuids", uuids);
            this.uuids = uuids;
            return this;
        }

        @Override
        public JoinWebLockProcessWhiteListRequest build() {
            return new JoinWebLockProcessWhiteListRequest(this);
        } 

    } 

}
