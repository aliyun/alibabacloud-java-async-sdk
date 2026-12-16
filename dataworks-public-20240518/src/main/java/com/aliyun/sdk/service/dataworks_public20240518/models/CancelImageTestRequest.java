// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link CancelImageTestRequest} extends {@link RequestModel}
 *
 * <p>CancelImageTestRequest</p>
 */
public class CancelImageTestRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Id")
    @com.aliyun.core.annotation.Validation(required = true)
    private String id;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProcessId")
    private String processId;

    private CancelImageTestRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.id = builder.id;
        this.processId = builder.processId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CancelImageTestRequest create() {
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
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return processId
     */
    public String getProcessId() {
        return this.processId;
    }

    public static final class Builder extends Request.Builder<CancelImageTestRequest, Builder> {
        private String regionId; 
        private String id; 
        private String processId; 

        private Builder() {
            super();
        } 

        private Builder(CancelImageTestRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.id = request.id;
            this.processId = request.processId;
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
         * <p>The ID of the image for which you want to cancel the test.</p>
         * <ul>
         * <li>If you omit <code>ProcessId</code>, the current test of the image is canceled. You can call the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListImages">ListImages</a> operation to find the target image and confirm that <code>PagingInfo.ImageList[].PublishStage</code> is <code>Testing</code>.</li>
         * <li>If you specify <code>ProcessId</code>, the specified test execution is canceled. Use the <code>Data.ProcessId</code> value returned when you call the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/RunImageTest">RunImageTest</a> operation for the same image.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Custom_image_xxxx_xxxx</p>
         */
        public Builder id(String id) {
            this.putBodyParameter("Id", id);
            this.id = id;
            return this;
        }

        /**
         * <p>The ID of the image test execution to cancel.</p>
         * 
         * <strong>example:</strong>
         * <p>582d4896-d224-413b-b883-239eeebe0bc5</p>
         */
        public Builder processId(String processId) {
            this.putBodyParameter("ProcessId", processId);
            this.processId = processId;
            return this;
        }

        @Override
        public CancelImageTestRequest build() {
            return new CancelImageTestRequest(this);
        } 

    } 

}
