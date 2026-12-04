// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.voicenavigator20180612.models;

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
 * {@link ExportConversationDetailsRequest} extends {@link RequestModel}
 *
 * <p>ExportConversationDetailsRequest</p>
 */
public class ExportConversationDetailsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AbTestId")
    private String abTestId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BeginTimeLeftRange")
    private Long beginTimeLeftRange;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BeginTimeRightRange")
    private Long beginTimeRightRange;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CallingNumber")
    private String callingNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DebugConversation")
    private Integer debugConversation;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Options")
    private java.util.List<String> options;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Result")
    private Integer result;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RoundsLeftRange")
    private Integer roundsLeftRange;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RoundsRightRange")
    private Integer roundsRightRange;

    private ExportConversationDetailsRequest(Builder builder) {
        super(builder);
        this.abTestId = builder.abTestId;
        this.beginTimeLeftRange = builder.beginTimeLeftRange;
        this.beginTimeRightRange = builder.beginTimeRightRange;
        this.callingNumber = builder.callingNumber;
        this.debugConversation = builder.debugConversation;
        this.instanceId = builder.instanceId;
        this.options = builder.options;
        this.result = builder.result;
        this.roundsLeftRange = builder.roundsLeftRange;
        this.roundsRightRange = builder.roundsRightRange;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExportConversationDetailsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return abTestId
     */
    public String getAbTestId() {
        return this.abTestId;
    }

    /**
     * @return beginTimeLeftRange
     */
    public Long getBeginTimeLeftRange() {
        return this.beginTimeLeftRange;
    }

    /**
     * @return beginTimeRightRange
     */
    public Long getBeginTimeRightRange() {
        return this.beginTimeRightRange;
    }

    /**
     * @return callingNumber
     */
    public String getCallingNumber() {
        return this.callingNumber;
    }

    /**
     * @return debugConversation
     */
    public Integer getDebugConversation() {
        return this.debugConversation;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return options
     */
    public java.util.List<String> getOptions() {
        return this.options;
    }

    /**
     * @return result
     */
    public Integer getResult() {
        return this.result;
    }

    /**
     * @return roundsLeftRange
     */
    public Integer getRoundsLeftRange() {
        return this.roundsLeftRange;
    }

    /**
     * @return roundsRightRange
     */
    public Integer getRoundsRightRange() {
        return this.roundsRightRange;
    }

    public static final class Builder extends Request.Builder<ExportConversationDetailsRequest, Builder> {
        private String abTestId; 
        private Long beginTimeLeftRange; 
        private Long beginTimeRightRange; 
        private String callingNumber; 
        private Integer debugConversation; 
        private String instanceId; 
        private java.util.List<String> options; 
        private Integer result; 
        private Integer roundsLeftRange; 
        private Integer roundsRightRange; 

        private Builder() {
            super();
        } 

        private Builder(ExportConversationDetailsRequest request) {
            super(request);
            this.abTestId = request.abTestId;
            this.beginTimeLeftRange = request.beginTimeLeftRange;
            this.beginTimeRightRange = request.beginTimeRightRange;
            this.callingNumber = request.callingNumber;
            this.debugConversation = request.debugConversation;
            this.instanceId = request.instanceId;
            this.options = request.options;
            this.result = request.result;
            this.roundsLeftRange = request.roundsLeftRange;
            this.roundsRightRange = request.roundsRightRange;
        } 

        /**
         * <p>The ABTest ID.</p>
         */
        public Builder abTestId(String abTestId) {
            this.putQueryParameter("AbTestId", abTestId);
            this.abTestId = abTestId;
            return this;
        }

        /**
         * <p>The lower bound of the start date range.</p>
         * 
         * <strong>example:</strong>
         * <p>1582266750353</p>
         */
        public Builder beginTimeLeftRange(Long beginTimeLeftRange) {
            this.putQueryParameter("BeginTimeLeftRange", beginTimeLeftRange);
            this.beginTimeLeftRange = beginTimeLeftRange;
            return this;
        }

        /**
         * <p>The upper bound of the start date range.</p>
         * 
         * <strong>example:</strong>
         * <p>1640793599000</p>
         */
        public Builder beginTimeRightRange(Long beginTimeRightRange) {
            this.putQueryParameter("BeginTimeRightRange", beginTimeRightRange);
            this.beginTimeRightRange = beginTimeRightRange;
            return this;
        }

        /**
         * <p>The calling number.</p>
         * 
         * <strong>example:</strong>
         * <p>13581588**</p>
         */
        public Builder callingNumber(String callingNumber) {
            this.putQueryParameter("CallingNumber", callingNumber);
            this.callingNumber = callingNumber;
            return this;
        }

        /**
         * DebugConversation.
         */
        public Builder debugConversation(Integer debugConversation) {
            this.putQueryParameter("DebugConversation", debugConversation);
            this.debugConversation = debugConversation;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>6c01a99f-1b72-4f75-a8bd-3875766bd19d</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The optional parameters.</p>
         */
        public Builder options(java.util.List<String> options) {
            this.putQueryParameter("Options", options);
            this.options = options;
            return this;
        }

        /**
         * Result.
         */
        public Builder result(Integer result) {
            this.putQueryParameter("Result", result);
            this.result = result;
            return this;
        }

        /**
         * RoundsLeftRange.
         */
        public Builder roundsLeftRange(Integer roundsLeftRange) {
            this.putQueryParameter("RoundsLeftRange", roundsLeftRange);
            this.roundsLeftRange = roundsLeftRange;
            return this;
        }

        /**
         * RoundsRightRange.
         */
        public Builder roundsRightRange(Integer roundsRightRange) {
            this.putQueryParameter("RoundsRightRange", roundsRightRange);
            this.roundsRightRange = roundsRightRange;
            return this;
        }

        @Override
        public ExportConversationDetailsRequest build() {
            return new ExportConversationDetailsRequest(this);
        } 

    } 

}
