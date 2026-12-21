// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ada20260701.models;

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
 * {@link CreateDashboardSourceUploadRequest} extends {@link RequestModel}
 *
 * <p>CreateDashboardSourceUploadRequest</p>
 */
public class CreateDashboardSourceUploadRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Endpoint")
    private String endpoint;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SizeBytes")
    @com.aliyun.core.annotation.Validation(required = true, maximum = 2097152, minimum = 1)
    private Integer sizeBytes;

    private CreateDashboardSourceUploadRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.endpoint = builder.endpoint;
        this.sizeBytes = builder.sizeBytes;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDashboardSourceUploadRequest create() {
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
     * @return endpoint
     */
    public String getEndpoint() {
        return this.endpoint;
    }

    /**
     * @return sizeBytes
     */
    public Integer getSizeBytes() {
        return this.sizeBytes;
    }

    public static final class Builder extends Request.Builder<CreateDashboardSourceUploadRequest, Builder> {
        private String regionId; 
        private String endpoint; 
        private Integer sizeBytes; 

        private Builder() {
            super();
        } 

        private Builder(CreateDashboardSourceUploadRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.endpoint = request.endpoint;
            this.sizeBytes = request.sizeBytes;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The Object Storage Service (OSS) upload endpoint type. Valid values: <code>PUBLIC</code> (Internet endpoint, default) and <code>VPC</code> (Alibaba Cloud internal VPC endpoint).</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLIC</p>
         */
        public Builder endpoint(String endpoint) {
            this.putBodyParameter("Endpoint", endpoint);
            this.endpoint = endpoint;
            return this;
        }

        /**
         * <p>The exact byte size of the envelope JSON file to be uploaded, in bytes. Valid values: 1 to 2097152 (2 MiB). The actual size of the uploaded file must strictly match this value.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2048</p>
         */
        public Builder sizeBytes(Integer sizeBytes) {
            this.putBodyParameter("SizeBytes", sizeBytes);
            this.sizeBytes = sizeBytes;
            return this;
        }

        @Override
        public CreateDashboardSourceUploadRequest build() {
            return new CreateDashboardSourceUploadRequest(this);
        } 

    } 

}
