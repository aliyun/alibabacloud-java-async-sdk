// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dm20151123.models;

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
 * {@link ValidateEmailRequest} extends {@link RequestModel}
 *
 * <p>ValidateEmailRequest</p>
 */
public class ValidateEmailRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("Region")
    private String region;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AsyncOnRateLimit")
    private Boolean asyncOnRateLimit;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CheckGraylist")
    private Boolean checkGraylist;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Email")
    @com.aliyun.core.annotation.Validation(required = true)
    private String email;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProbeType")
    private String probeType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Timeout")
    private Long timeout;

    private ValidateEmailRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.region = builder.region;
        this.asyncOnRateLimit = builder.asyncOnRateLimit;
        this.checkGraylist = builder.checkGraylist;
        this.email = builder.email;
        this.probeType = builder.probeType;
        this.timeout = builder.timeout;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ValidateEmailRequest create() {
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
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return asyncOnRateLimit
     */
    public Boolean getAsyncOnRateLimit() {
        return this.asyncOnRateLimit;
    }

    /**
     * @return checkGraylist
     */
    public Boolean getCheckGraylist() {
        return this.checkGraylist;
    }

    /**
     * @return email
     */
    public String getEmail() {
        return this.email;
    }

    /**
     * @return probeType
     */
    public String getProbeType() {
        return this.probeType;
    }

    /**
     * @return timeout
     */
    public Long getTimeout() {
        return this.timeout;
    }

    public static final class Builder extends Request.Builder<ValidateEmailRequest, Builder> {
        private String regionId; 
        private String region; 
        private Boolean asyncOnRateLimit; 
        private Boolean checkGraylist; 
        private String email; 
        private String probeType; 
        private Long timeout; 

        private Builder() {
            super();
        } 

        private Builder(ValidateEmailRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.region = request.region;
            this.asyncOnRateLimit = request.asyncOnRateLimit;
            this.checkGraylist = request.checkGraylist;
            this.email = request.email;
            this.probeType = request.probeType;
            this.timeout = request.timeout;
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
         * Region.
         */
        public Builder region(String region) {
            this.putHostParameter("Region", region);
            this.region = region;
            return this;
        }

        /**
         * <p>Specifies whether to allow requests to be transferred to an asynchronous queue for delayed processing when the IP pool rate limit is reached.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder asyncOnRateLimit(Boolean asyncOnRateLimit) {
            this.putQueryParameter("AsyncOnRateLimit", asyncOnRateLimit);
            this.asyncOnRateLimit = asyncOnRateLimit;
            return this;
        }

        /**
         * <p>Specifies whether to check the graylist. Default value: false. The result is asynchronously notified through EventBridge.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder checkGraylist(Boolean checkGraylist) {
            this.putQueryParameter("CheckGraylist", checkGraylist);
            this.checkGraylist = checkGraylist;
            return this;
        }

        /**
         * <p>The email address to be validated.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:xxx@yyy.com">xxx@yyy.com</a></p>
         */
        public Builder email(String email) {
            this.putQueryParameter("Email", email);
            this.email = email;
            return this;
        }

        /**
         * <p>The check type. Valid values:</p>
         * <ul>
         * <li>FULL: enables all check capabilities, including SMTP probing. Because SMTP probing involves remote connections, the overall latency is high. This value is suitable for scenarios that are not sensitive to response time. A single check consumes one address validation quota. In this mode, the UNKNOWN status is not metered.</li>
         * <li>BASIC_ONLY: enables all check capabilities except SMTP probing, with low latency. This value is suitable for scenarios that are sensitive to response time, such as real-time validation of email addresses during registration to check whether the address is a disposable email or an abnormal address such as an MX forwarding address, to defend against batch registration by the cyber underground economy chain. A single check consumes one-third of an address validation quota. In this mode, the UNKNOWN status is metered.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>FULL</p>
         */
        public Builder probeType(String probeType) {
            this.putQueryParameter("ProbeType", probeType);
            this.probeType = probeType;
            return this;
        }

        /**
         * <p>The timeout period for the check, in seconds. If this parameter is not specified or is set to 0, the default value is 20 seconds in FULL mode and 3 seconds in BASIC_ONLY mode. If a value from 1 to 20 is specified, the specified value is used. If a value greater than 20 is specified, 20 seconds is used. This value specifies the maximum wait time for the check. The check returns immediately if it completes early. Overhead such as quota checks is not included in the timeout period.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder timeout(Long timeout) {
            this.putQueryParameter("Timeout", timeout);
            this.timeout = timeout;
            return this;
        }

        @Override
        public ValidateEmailRequest build() {
            return new ValidateEmailRequest(this);
        } 

    } 

}
