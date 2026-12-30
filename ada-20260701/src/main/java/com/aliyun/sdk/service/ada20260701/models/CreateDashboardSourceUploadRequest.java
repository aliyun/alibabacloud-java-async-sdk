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
    @com.aliyun.core.annotation.NameInMap("Purpose")
    private String purpose;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SizeBytes")
    @com.aliyun.core.annotation.Validation(required = true, maximum = 2097152, minimum = 1)
    private Integer sizeBytes;

    private CreateDashboardSourceUploadRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.endpoint = builder.endpoint;
        this.purpose = builder.purpose;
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
     * @return purpose
     */
    public String getPurpose() {
        return this.purpose;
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
        private String purpose; 
        private Integer sizeBytes; 

        private Builder() {
            super();
        } 

        private Builder(CreateDashboardSourceUploadRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.endpoint = request.endpoint;
            this.purpose = request.purpose;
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
         * <p>The type of the Object Storage Service (OSS) upload endpoint. Valid values:</p>
         * <ul>
         * <li>PUBLIC: the public endpoint. This is the default value.</li>
         * <li>VPC: the VPC endpoint on the Alibaba Cloud internal network.</li>
         * </ul>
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
         * <p>The purpose of the uploaded file. Valid values:</p>
         * <ul>
         * <li>SOURCE: the authoring source JSON file. This is the default value. The maximum size is 2 MiB. The file name is source.json and the media type is application/json.</li>
         * <li>THUMBNAIL: the WebP thumbnail of the dashboard. The maximum size is 512 KiB. The file name is thumbnail.webp and the media type is image/webp.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SOURCE</p>
         */
        public Builder purpose(String purpose) {
            this.putBodyParameter("Purpose", purpose);
            this.purpose = purpose;
            return this;
        }

        /**
         * <p>The exact size in bytes of the envelope JSON file to be uploaded. Valid values: 1 to 2097152 (2 MiB). The actual size of the uploaded file must strictly match this value.</p>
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
