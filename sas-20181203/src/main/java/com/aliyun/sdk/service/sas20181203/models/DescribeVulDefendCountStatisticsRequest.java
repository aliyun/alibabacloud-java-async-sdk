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
 * {@link DescribeVulDefendCountStatisticsRequest} extends {@link RequestModel}
 *
 * <p>DescribeVulDefendCountStatisticsRequest</p>
 */
public class DescribeVulDefendCountStatisticsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VulType")
    private String vulType;

    private DescribeVulDefendCountStatisticsRequest(Builder builder) {
        super(builder);
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.vulType = builder.vulType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeVulDefendCountStatisticsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return vulType
     */
    public String getVulType() {
        return this.vulType;
    }

    public static final class Builder extends Request.Builder<DescribeVulDefendCountStatisticsRequest, Builder> {
        private Long resourceDirectoryAccountId; 
        private String vulType; 

        private Builder() {
            super();
        } 

        private Builder(DescribeVulDefendCountStatisticsRequest request) {
            super(request);
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.vulType = request.vulType;
        } 

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud accounts).</p>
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
         * <p>The type of the vulnerability to query. Valid values:</p>
         * <ul>
         * <li>app: application vulnerability</li>
         * <li>emg: emergency vulnerability</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>emg</p>
         */
        public Builder vulType(String vulType) {
            this.putQueryParameter("VulType", vulType);
            this.vulType = vulType;
            return this;
        }

        @Override
        public DescribeVulDefendCountStatisticsRequest build() {
            return new DescribeVulDefendCountStatisticsRequest(this);
        } 

    } 

}
