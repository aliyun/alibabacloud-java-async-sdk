// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wyota20210420.models;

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
 * {@link DownloadBindDevicesTemplateRequest} extends {@link RequestModel}
 *
 * <p>DownloadBindDevicesTemplateRequest</p>
 */
public class DownloadBindDevicesTemplateRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("MainBizType")
    private String mainBizType;

    private DownloadBindDevicesTemplateRequest(Builder builder) {
        super(builder);
        this.mainBizType = builder.mainBizType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DownloadBindDevicesTemplateRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return mainBizType
     */
    public String getMainBizType() {
        return this.mainBizType;
    }

    public static final class Builder extends Request.Builder<DownloadBindDevicesTemplateRequest, Builder> {
        private String mainBizType; 

        private Builder() {
            super();
        } 

        private Builder(DownloadBindDevicesTemplateRequest request) {
            super(request);
            this.mainBizType = request.mainBizType;
        } 

        /**
         * <p>The main business type.</p>
         * 
         * <strong>example:</strong>
         * <p>enterprise</p>
         */
        public Builder mainBizType(String mainBizType) {
            this.putBodyParameter("MainBizType", mainBizType);
            this.mainBizType = mainBizType;
            return this;
        }

        @Override
        public DownloadBindDevicesTemplateRequest build() {
            return new DownloadBindDevicesTemplateRequest(this);
        } 

    } 

}
