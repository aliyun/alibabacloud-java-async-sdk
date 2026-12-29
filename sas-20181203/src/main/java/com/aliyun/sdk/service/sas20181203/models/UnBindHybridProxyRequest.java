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
 * {@link UnBindHybridProxyRequest} extends {@link RequestModel}
 *
 * <p>UnBindHybridProxyRequest</p>
 */
public class UnBindHybridProxyRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClusterName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String clusterName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("YundunUuids")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> yundunUuids;

    private UnBindHybridProxyRequest(Builder builder) {
        super(builder);
        this.clusterName = builder.clusterName;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.yundunUuids = builder.yundunUuids;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UnBindHybridProxyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clusterName
     */
    public String getClusterName() {
        return this.clusterName;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return yundunUuids
     */
    public java.util.List<String> getYundunUuids() {
        return this.yundunUuids;
    }

    public static final class Builder extends Request.Builder<UnBindHybridProxyRequest, Builder> {
        private String clusterName; 
        private Long resourceDirectoryAccountId; 
        private java.util.List<String> yundunUuids; 

        private Builder() {
            super();
        } 

        private Builder(UnBindHybridProxyRequest request) {
            super(request);
            this.clusterName = request.clusterName;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.yundunUuids = request.yundunUuids;
        } 

        /**
         * <p>The name of the proxy cluster.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>proxy-test</p>
         */
        public Builder clusterName(String clusterName) {
            this.putQueryParameter("ClusterName", clusterName);
            this.clusterName = clusterName;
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
         * <p>The list of Security Center client UUIDs for the machines connected to the proxy.</p>
         * <p>This parameter is required.</p>
         */
        public Builder yundunUuids(java.util.List<String> yundunUuids) {
            this.putQueryParameter("YundunUuids", yundunUuids);
            this.yundunUuids = yundunUuids;
            return this;
        }

        @Override
        public UnBindHybridProxyRequest build() {
            return new UnBindHybridProxyRequest(this);
        } 

    } 

}
