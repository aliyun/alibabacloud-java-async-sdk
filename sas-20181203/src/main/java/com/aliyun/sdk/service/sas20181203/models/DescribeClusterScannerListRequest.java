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
 * {@link DescribeClusterScannerListRequest} extends {@link RequestModel}
 *
 * <p>DescribeClusterScannerListRequest</p>
 */
public class DescribeClusterScannerListRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClusterIdList")
    private java.util.List<String> clusterIdList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StatusList")
    private java.util.List<String> statusList;

    private DescribeClusterScannerListRequest(Builder builder) {
        super(builder);
        this.clusterIdList = builder.clusterIdList;
        this.lang = builder.lang;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.statusList = builder.statusList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeClusterScannerListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clusterIdList
     */
    public java.util.List<String> getClusterIdList() {
        return this.clusterIdList;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return statusList
     */
    public java.util.List<String> getStatusList() {
        return this.statusList;
    }

    public static final class Builder extends Request.Builder<DescribeClusterScannerListRequest, Builder> {
        private java.util.List<String> clusterIdList; 
        private String lang; 
        private Long resourceDirectoryAccountId; 
        private java.util.List<String> statusList; 

        private Builder() {
            super();
        } 

        private Builder(DescribeClusterScannerListRequest request) {
            super(request);
            this.clusterIdList = request.clusterIdList;
            this.lang = request.lang;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.statusList = request.statusList;
        } 

        /**
         * <p>The list of cluster IDs.</p>
         * <p>You must specify at least one of StatusList and ClusterIdList. If neither is specified, the API returns HTTP 400 with the error code InvalidParam.</p>
         * <p>An ACK container cluster must exist before the call. You can obtain cluster IDs by calling the <a href="https://api.aliyun.com/document/CS/2015-12-15/DescribeClusters">DescribeClusters</a> operation of Container Service.</p>
         */
        public Builder clusterIdList(java.util.List<String> clusterIdList) {
            this.putQueryParameter("ClusterIdList", clusterIdList);
            this.clusterIdList = clusterIdList;
            return this;
        }

        /**
         * <p>The language of the request and response.</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese</li>
         * <li><strong>en</strong>: English</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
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
         * <p>The list of scanner statuses. Valid values:</p>
         * <ul>
         * <li><strong>online</strong>: Running</li>
         * <li><strong>offline</strong>: Offline</li>
         * <li><strong>not_installed</strong>: Not installed</li>
         * </ul>
         * <p>You must specify at least one of StatusList and ClusterIdList. If neither is specified, the API returns HTTP 400 with the error code InvalidParam.</p>
         * <p>If you specify a value other than online, offline, or not_installed, the service does not return a parameter validation error. Instead, it returns an empty list.</p>
         */
        public Builder statusList(java.util.List<String> statusList) {
            this.putQueryParameter("StatusList", statusList);
            this.statusList = statusList;
            return this;
        }

        @Override
        public DescribeClusterScannerListRequest build() {
            return new DescribeClusterScannerListRequest(this);
        } 

    } 

}
