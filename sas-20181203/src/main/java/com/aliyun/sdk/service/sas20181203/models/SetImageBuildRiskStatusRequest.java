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
 * {@link SetImageBuildRiskStatusRequest} extends {@link RequestModel}
 *
 * <p>SetImageBuildRiskStatusRequest</p>
 */
public class SetImageBuildRiskStatusRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ImageUuids")
    private String imageUuids;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RiskKey")
    private String riskKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private Integer status;

    private SetImageBuildRiskStatusRequest(Builder builder) {
        super(builder);
        this.imageUuids = builder.imageUuids;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.riskKey = builder.riskKey;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetImageBuildRiskStatusRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return imageUuids
     */
    public String getImageUuids() {
        return this.imageUuids;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return riskKey
     */
    public String getRiskKey() {
        return this.riskKey;
    }

    /**
     * @return status
     */
    public Integer getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<SetImageBuildRiskStatusRequest, Builder> {
        private String imageUuids; 
        private Long resourceDirectoryAccountId; 
        private String riskKey; 
        private Integer status; 

        private Builder() {
            super();
        } 

        private Builder(SetImageBuildRiskStatusRequest request) {
            super(request);
            this.imageUuids = request.imageUuids;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.riskKey = request.riskKey;
            this.status = request.status;
        } 

        /**
         * <p>The list of image UUIDs. Separate multiple UUIDs with commas.</p>
         * <blockquote>
         * <p>Call the <a href="~~DescribeImageInstances~~">DescribeImageInstances</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>f382fccd88b94c5c8c864def681*****,ac32fccd88b94c5c8c864def681*****</p>
         */
        public Builder imageUuids(String imageUuids) {
            this.putQueryParameter("ImageUuids", imageUuids);
            this.imageUuids = imageUuids;
            return this;
        }

        /**
         * <p>The ID of the member accounts of the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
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
         * <p>The risk keyword.</p>
         * 
         * <strong>example:</strong>
         * <p>risk.type</p>
         */
        public Builder riskKey(String riskKey) {
            this.putQueryParameter("RiskKey", riskKey);
            this.riskKey = riskKey;
            return this;
        }

        /**
         * <p>The status. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Unhandled.</li>
         * <li><strong>1</strong>: Ignored.</li>
         * <li><strong>2</strong>: False positive.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder status(Integer status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        @Override
        public SetImageBuildRiskStatusRequest build() {
            return new SetImageBuildRiskStatusRequest(this);
        } 

    } 

}
