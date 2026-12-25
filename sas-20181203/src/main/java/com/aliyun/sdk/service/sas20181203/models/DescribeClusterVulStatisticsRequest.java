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
 * {@link DescribeClusterVulStatisticsRequest} extends {@link RequestModel}
 *
 * <p>DescribeClusterVulStatisticsRequest</p>
 */
public class DescribeClusterVulStatisticsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClusterId")
    private String clusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Types")
    private String types;

    private DescribeClusterVulStatisticsRequest(Builder builder) {
        super(builder);
        this.clusterId = builder.clusterId;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.types = builder.types;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeClusterVulStatisticsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clusterId
     */
    public String getClusterId() {
        return this.clusterId;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return types
     */
    public String getTypes() {
        return this.types;
    }

    public static final class Builder extends Request.Builder<DescribeClusterVulStatisticsRequest, Builder> {
        private String clusterId; 
        private Long resourceDirectoryAccountId; 
        private String types; 

        private Builder() {
            super();
        } 

        private Builder(DescribeClusterVulStatisticsRequest request) {
            super(request);
            this.clusterId = request.clusterId;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.types = request.types;
        } 

        /**
         * <p>The ID of the container cluster.</p>
         * <blockquote>
         * <p>Note: This parameter is actually required. If it is not provided, the API returns error code -101 (HTTP 400) with the error message &quot;illegal parameter, param is clusterId&quot;.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>c471f0f61b9c04f8380556e922cf1****</p>
         */
        public Builder clusterId(String clusterId) {
            this.putQueryParameter("ClusterId", clusterId);
            this.clusterId = clusterId;
            return this;
        }

        /**
         * ResourceDirectoryAccountId.
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The type of vulnerability that you want to query. Valid values:</p>
         * <ul>
         * <li><strong>cve</strong>: Linux software vulnerabilities</li>
         * <li><strong>app</strong>: application vulnerabilities</li>
         * <li><strong>sca</strong>: software composition analysis (SCA) vulnerabilities</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cve,app,sca</p>
         */
        public Builder types(String types) {
            this.putQueryParameter("Types", types);
            this.types = types;
            return this;
        }

        @Override
        public DescribeClusterVulStatisticsRequest build() {
            return new DescribeClusterVulStatisticsRequest(this);
        } 

    } 

}
