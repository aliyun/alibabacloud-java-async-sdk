// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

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
 * {@link DescribeInventoryFileUploadSignatureRequest} extends {@link RequestModel}
 *
 * <p>DescribeInventoryFileUploadSignatureRequest</p>
 */
public class DescribeInventoryFileUploadSignatureRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("JobToken")
    private String jobToken;

    private DescribeInventoryFileUploadSignatureRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.jobToken = builder.jobToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeInventoryFileUploadSignatureRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return jobToken
     */
    public String getJobToken() {
        return this.jobToken;
    }

    public static final class Builder extends Request.Builder<DescribeInventoryFileUploadSignatureRequest, Builder> {
        private String regionId; 
        private String jobToken; 

        private Builder() {
            super();
        } 

        private Builder(DescribeInventoryFileUploadSignatureRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.jobToken = request.jobToken;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The idempotency token for the upload directory. You can pass an inventory task draft ID or a client-generated UUID. If not specified, the server generates a random directory.</p>
         * 
         * <strong>example:</strong>
         * <p>inventory-draft-20260613</p>
         */
        public Builder jobToken(String jobToken) {
            this.putQueryParameter("JobToken", jobToken);
            this.jobToken = jobToken;
            return this;
        }

        @Override
        public DescribeInventoryFileUploadSignatureRequest build() {
            return new DescribeInventoryFileUploadSignatureRequest(this);
        } 

    } 

}
