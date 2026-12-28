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
 * {@link ModifyImageFixCycleConfigRequest} extends {@link RequestModel}
 *
 * <p>ModifyImageFixCycleConfigRequest</p>
 */
public class ModifyImageFixCycleConfigRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ImageFixCycle")
    private Integer imageFixCycle;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ImageFixSwitch")
    private String imageFixSwitch;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ImageFixTarget")
    private String imageFixTarget;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ImageTimeRange")
    private Integer imageTimeRange;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    private ModifyImageFixCycleConfigRequest(Builder builder) {
        super(builder);
        this.imageFixCycle = builder.imageFixCycle;
        this.imageFixSwitch = builder.imageFixSwitch;
        this.imageFixTarget = builder.imageFixTarget;
        this.imageTimeRange = builder.imageTimeRange;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyImageFixCycleConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return imageFixCycle
     */
    public Integer getImageFixCycle() {
        return this.imageFixCycle;
    }

    /**
     * @return imageFixSwitch
     */
    public String getImageFixSwitch() {
        return this.imageFixSwitch;
    }

    /**
     * @return imageFixTarget
     */
    public String getImageFixTarget() {
        return this.imageFixTarget;
    }

    /**
     * @return imageTimeRange
     */
    public Integer getImageTimeRange() {
        return this.imageTimeRange;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static final class Builder extends Request.Builder<ModifyImageFixCycleConfigRequest, Builder> {
        private Integer imageFixCycle; 
        private String imageFixSwitch; 
        private String imageFixTarget; 
        private Integer imageTimeRange; 
        private Long resourceDirectoryAccountId; 

        private Builder() {
            super();
        } 

        private Builder(ModifyImageFixCycleConfigRequest request) {
            super(request);
            this.imageFixCycle = request.imageFixCycle;
            this.imageFixSwitch = request.imageFixSwitch;
            this.imageFixTarget = request.imageFixTarget;
            this.imageTimeRange = request.imageTimeRange;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
        } 

        /**
         * <p>The scheduled fix cycle. Unit: days.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        public Builder imageFixCycle(Integer imageFixCycle) {
            this.putBodyParameter("ImageFixCycle", imageFixCycle);
            this.imageFixCycle = imageFixCycle;
            return this;
        }

        /**
         * <p>The scheduled image fix switch.</p>
         * <ul>
         * <li><strong>on</strong>: Enabled.</li>
         * <li><strong>off</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        public Builder imageFixSwitch(String imageFixSwitch) {
            this.putBodyParameter("ImageFixSwitch", imageFixSwitch);
            this.imageFixSwitch = imageFixSwitch;
            return this;
        }

        /**
         * <p>The scope of scheduled image fixes. This parameter is in JSON format and includes the following fields:</p>
         * <ul>
         * <li><strong>type</strong>: The target type. Fixed value: repo.</li>
         * <li><strong>target</strong>: The target content. Format: namespace/image repository.</li>
         * </ul>
         * <p>This parameter is required when ImageFixSwitch is set to on. If this parameter is not provided, the service returns HTTP 400, error code -101, and the error message &quot;illegal parameter, param is fixTarget&quot;.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;repo&quot;,&quot;target&quot;:[&quot;cdp-uat/zentao&quot;,&quot;qa-dac/yyuan9&quot;,&quot;cafdms-qa/xxl-job-admin&quot;]}</p>
         */
        public Builder imageFixTarget(String imageFixTarget) {
            this.putBodyParameter("ImageFixTarget", imageFixTarget);
            this.imageFixTarget = imageFixTarget;
            return this;
        }

        /**
         * <p>The time range during which the image was modified. Unit: days.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder imageTimeRange(Integer imageTimeRange) {
            this.putBodyParameter("ImageTimeRange", imageTimeRange);
            this.imageTimeRange = imageTimeRange;
            return this;
        }

        /**
         * <p>The ID of the resource folder member account (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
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

        @Override
        public ModifyImageFixCycleConfigRequest build() {
            return new ModifyImageFixCycleConfigRequest(this);
        } 

    } 

}
