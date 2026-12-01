// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link CreateSitePairResponseBody} extends {@link TeaModel}
 *
 * <p>CreateSitePairResponseBody</p>
 */
public class CreateSitePairResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("PrimarySiteId")
    private String primarySiteId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SecondarySiteId")
    private String secondarySiteId;

    @com.aliyun.core.annotation.NameInMap("SitePairId")
    private String sitePairId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private CreateSitePairResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.primarySiteId = builder.primarySiteId;
        this.requestId = builder.requestId;
        this.secondarySiteId = builder.secondarySiteId;
        this.sitePairId = builder.sitePairId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSitePairResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return primarySiteId
     */
    public String getPrimarySiteId() {
        return this.primarySiteId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return secondarySiteId
     */
    public String getSecondarySiteId() {
        return this.secondarySiteId;
    }

    /**
     * @return sitePairId
     */
    public String getSitePairId() {
        return this.sitePairId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private String primarySiteId; 
        private String requestId; 
        private String secondarySiteId; 
        private String sitePairId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(CreateSitePairResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.primarySiteId = model.primarySiteId;
            this.requestId = model.requestId;
            this.secondarySiteId = model.secondarySiteId;
            this.sitePairId = model.sitePairId;
            this.success = model.success;
        } 

        /**
         * <p>The return code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The ID of the primary site.</p>
         * 
         * <strong>example:</strong>
         * <p>si-0001jntih0phb0i2w1ya</p>
         */
        public Builder primarySiteId(String primarySiteId) {
            this.primarySiteId = primarySiteId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>D14F1EB0-30B7-5A38-92E7-C2D11077D5CA</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the secondary site.</p>
         * 
         * <strong>example:</strong>
         * <p>si-000imvpcegvbh6i5kd2u</p>
         */
        public Builder secondarySiteId(String secondarySiteId) {
            this.secondarySiteId = secondarySiteId;
            return this;
        }

        /**
         * <p>The site pair ID.</p>
         * 
         * <strong>example:</strong>
         * <p>s-000bvn4shsuhq4cph5i8</p>
         */
        public Builder sitePairId(String sitePairId) {
            this.sitePairId = sitePairId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public CreateSitePairResponseBody build() {
            return new CreateSitePairResponseBody(this);
        } 

    } 

}
