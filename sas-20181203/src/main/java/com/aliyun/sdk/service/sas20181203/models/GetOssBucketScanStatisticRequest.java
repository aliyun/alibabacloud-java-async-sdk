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
 * {@link GetOssBucketScanStatisticRequest} extends {@link RequestModel}
 *
 * <p>GetOssBucketScanStatisticRequest</p>
 */
public class GetOssBucketScanStatisticRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketNameList")
    private java.util.List<String> bucketNameList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Source")
    private String source;

    private GetOssBucketScanStatisticRequest(Builder builder) {
        super(builder);
        this.bucketNameList = builder.bucketNameList;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.source = builder.source;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetOssBucketScanStatisticRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bucketNameList
     */
    public java.util.List<String> getBucketNameList() {
        return this.bucketNameList;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    public static final class Builder extends Request.Builder<GetOssBucketScanStatisticRequest, Builder> {
        private java.util.List<String> bucketNameList; 
        private Long resourceDirectoryAccountId; 
        private String source; 

        private Builder() {
            super();
        } 

        private Builder(GetOssBucketScanStatisticRequest request) {
            super(request);
            this.bucketNameList = request.bucketNameList;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.source = request.source;
        } 

        /**
         * <p>The list of bucket names.</p>
         */
        public Builder bucketNameList(java.util.List<String> bucketNameList) {
            this.putQueryParameter("BucketNameList", bucketNameList);
            this.bucketNameList = bucketNameList;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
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
         * <p>The data source. Valid values:</p>
         * <ul>
         * <li><strong>API</strong>: API detection</li>
         * <li><strong>OSS</strong>: OSS detection</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>API</p>
         */
        public Builder source(String source) {
            this.putQueryParameter("Source", source);
            this.source = source;
            return this;
        }

        @Override
        public GetOssBucketScanStatisticRequest build() {
            return new GetOssBucketScanStatisticRequest(this);
        } 

    } 

}
