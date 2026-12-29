// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.green20220302.models;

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
 * {@link MultiModalGuardAsyncResultResponseBody} extends {@link TeaModel}
 *
 * <p>MultiModalGuardAsyncResultResponseBody</p>
 */
public class MultiModalGuardAsyncResultResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private Integer code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private MultiModalGuardAsyncResultResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static MultiModalGuardAsyncResultResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public Integer getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Integer code; 
        private Data data; 
        private String message; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(MultiModalGuardAsyncResultResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(Integer code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The returned data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAAA-BBBB-CCCCC-DDDD-EEEEEEEE****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public MultiModalGuardAsyncResultResponseBody build() {
            return new MultiModalGuardAsyncResultResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link MultiModalGuardAsyncResultResponseBody} extends {@link TeaModel}
     *
     * <p>MultiModalGuardAsyncResultResponseBody</p>
     */
    public static class Result extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Confidence")
        private Float confidence;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Ext")
        private Object ext;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("Level")
        private String level;

        private Result(Builder builder) {
            this.confidence = builder.confidence;
            this.description = builder.description;
            this.ext = builder.ext;
            this.label = builder.label;
            this.level = builder.level;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Result create() {
            return builder().build();
        }

        /**
         * @return confidence
         */
        public Float getConfidence() {
            return this.confidence;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return ext
         */
        public Object getExt() {
            return this.ext;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return level
         */
        public String getLevel() {
            return this.level;
        }

        public static final class Builder {
            private Float confidence; 
            private String description; 
            private Object ext; 
            private String label; 
            private String level; 

            private Builder() {
            } 

            private Builder(Result model) {
                this.confidence = model.confidence;
                this.description = model.description;
                this.ext = model.ext;
                this.label = model.label;
                this.level = model.level;
            } 

            /**
             * <p>The confidence score. Valid values: 0 to 100. The score is accurate to two decimal places.</p>
             * 
             * <strong>example:</strong>
             * <p>90</p>
             */
            public Builder confidence(Float confidence) {
                this.confidence = confidence;
                return this;
            }

            /**
             * <p>The label description.</p>
             * 
             * <strong>example:</strong>
             * <p>Drugs</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The extended information of the detection result.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder ext(Object ext) {
                this.ext = ext;
                return this;
            }

            /**
             * <p>The label.</p>
             * 
             * <strong>example:</strong>
             * <p>drug</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The risk level. Valid values:</p>
             * <ul>
             * <li>high: High risk. If a custom dictionary is hit, the risk level defaults to high.</li>
             * <li>medium: Medium risk.</li>
             * <li>low: Low risk.</li>
             * <li>none: No risk detected.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>high</p>
             */
            public Builder level(String level) {
                this.level = level;
                return this;
            }

            public Result build() {
                return new Result(this);
            } 

        } 

    }
    /**
     * 
     * {@link MultiModalGuardAsyncResultResponseBody} extends {@link TeaModel}
     *
     * <p>MultiModalGuardAsyncResultResponseBody</p>
     */
    public static class Detail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Level")
        private String level;

        @com.aliyun.core.annotation.NameInMap("Result")
        private java.util.List<Result> result;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Detail(Builder builder) {
            this.level = builder.level;
            this.result = builder.result;
            this.suggestion = builder.suggestion;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Detail create() {
            return builder().build();
        }

        /**
         * @return level
         */
        public String getLevel() {
            return this.level;
        }

        /**
         * @return result
         */
        public java.util.List<Result> getResult() {
            return this.result;
        }

        /**
         * @return suggestion
         */
        public String getSuggestion() {
            return this.suggestion;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String level; 
            private java.util.List<Result> result; 
            private String suggestion; 
            private String type; 

            private Builder() {
            } 

            private Builder(Detail model) {
                this.level = model.level;
                this.result = model.result;
                this.suggestion = model.suggestion;
                this.type = model.type;
            } 

            /**
             * <p>The risk level. Valid values:</p>
             * <ul>
             * <li>high: High risk. If a custom dictionary is hit, the risk level defaults to high.</li>
             * <li>medium: Medium risk.</li>
             * <li>low: Low risk.</li>
             * <li>none: No risk detected.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>high</p>
             */
            public Builder level(String level) {
                this.level = level;
                return this;
            }

            /**
             * <p>The list of detection results.</p>
             */
            public Builder result(java.util.List<Result> result) {
                this.result = result;
                return this;
            }

            /**
             * <p>The moderation suggestion.</p>
             * <ul>
             * <li>block: Block.</li>
             * <li>pass: Pass.</li>
             * <li>watch: Watch.</li>
             * <li>mask: Mask.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>block</p>
             */
            public Builder suggestion(String suggestion) {
                this.suggestion = suggestion;
                return this;
            }

            /**
             * <p>The detection type. Valid values:</p>
             * <ul>
             * <li>contentModeration: Content compliance detection.</li>
             * <li>promptAttack: Prompt attack detection.</li>
             * <li>sensitiveData: Sensitive content detection.</li>
             * <li>modelHallucination: Model hallucination.</li>
             * <li>maliciousFile: Malicious file detection.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>contentModeration</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Detail build() {
                return new Detail(this);
            } 

        } 

    }
    /**
     * 
     * {@link MultiModalGuardAsyncResultResponseBody} extends {@link TeaModel}
     *
     * <p>MultiModalGuardAsyncResultResponseBody</p>
     */
    public static class SliceDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Detail")
        private java.util.List<Detail> detail;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private Long startTime;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        @com.aliyun.core.annotation.NameInMap("Text")
        private String text;

        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        private SliceDetails(Builder builder) {
            this.detail = builder.detail;
            this.endTime = builder.endTime;
            this.startTime = builder.startTime;
            this.suggestion = builder.suggestion;
            this.text = builder.text;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SliceDetails create() {
            return builder().build();
        }

        /**
         * @return detail
         */
        public java.util.List<Detail> getDetail() {
            return this.detail;
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        /**
         * @return startTime
         */
        public Long getStartTime() {
            return this.startTime;
        }

        /**
         * @return suggestion
         */
        public String getSuggestion() {
            return this.suggestion;
        }

        /**
         * @return text
         */
        public String getText() {
            return this.text;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private java.util.List<Detail> detail; 
            private Long endTime; 
            private Long startTime; 
            private String suggestion; 
            private String text; 
            private String url; 

            private Builder() {
            } 

            private Builder(SliceDetails model) {
                this.detail = model.detail;
                this.endTime = model.endTime;
                this.startTime = model.startTime;
                this.suggestion = model.suggestion;
                this.text = model.text;
                this.url = model.url;
            } 

            /**
             * <p>The detection details.</p>
             */
            public Builder detail(java.util.List<Detail> detail) {
                this.detail = detail;
                return this;
            }

            /**
             * <p>The end time of the segment, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The start time of the segment, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The moderation suggestion.</p>
             * <ul>
             * <li>block: Block.</li>
             * <li>pass: Pass.</li>
             * <li>watch: Watch.</li>
             * <li>mask: Mask.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>block</p>
             */
            public Builder suggestion(String suggestion) {
                this.suggestion = suggestion;
                return this;
            }

            /**
             * <p>The transcribed text of the audio segment.</p>
             * 
             * <strong>example:</strong>
             * <p>The weather is really nice today</p>
             */
            public Builder text(String text) {
                this.text = text;
                return this;
            }

            /**
             * <p>The temporary URL of the audio segment file.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://xxxx.abc.wav">http://xxxx.abc.wav</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public SliceDetails build() {
                return new SliceDetails(this);
            } 

        } 

    }
    /**
     * 
     * {@link MultiModalGuardAsyncResultResponseBody} extends {@link TeaModel}
     *
     * <p>MultiModalGuardAsyncResultResponseBody</p>
     */
    public static class AudioResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SliceDetails")
        private java.util.List<SliceDetails> sliceDetails;

        @com.aliyun.core.annotation.NameInMap("SliceNum")
        private Integer sliceNum;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        private AudioResult(Builder builder) {
            this.sliceDetails = builder.sliceDetails;
            this.sliceNum = builder.sliceNum;
            this.suggestion = builder.suggestion;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AudioResult create() {
            return builder().build();
        }

        /**
         * @return sliceDetails
         */
        public java.util.List<SliceDetails> getSliceDetails() {
            return this.sliceDetails;
        }

        /**
         * @return sliceNum
         */
        public Integer getSliceNum() {
            return this.sliceNum;
        }

        /**
         * @return suggestion
         */
        public String getSuggestion() {
            return this.suggestion;
        }

        public static final class Builder {
            private java.util.List<SliceDetails> sliceDetails; 
            private Integer sliceNum; 
            private String suggestion; 

            private Builder() {
            } 

            private Builder(AudioResult model) {
                this.sliceDetails = model.sliceDetails;
                this.sliceNum = model.sliceNum;
                this.suggestion = model.suggestion;
            } 

            /**
             * <p>The segment details.</p>
             */
            public Builder sliceDetails(java.util.List<SliceDetails> sliceDetails) {
                this.sliceDetails = sliceDetails;
                return this;
            }

            /**
             * <p>The number of segments.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder sliceNum(Integer sliceNum) {
                this.sliceNum = sliceNum;
                return this;
            }

            /**
             * <p>The suggestion.</p>
             * 
             * <strong>example:</strong>
             * <p>pass</p>
             */
            public Builder suggestion(String suggestion) {
                this.suggestion = suggestion;
                return this;
            }

            public AudioResult build() {
                return new AudioResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link MultiModalGuardAsyncResultResponseBody} extends {@link TeaModel}
     *
     * <p>MultiModalGuardAsyncResultResponseBody</p>
     */
    public static class DetailResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Confidence")
        private Float confidence;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Ext")
        private Object ext;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("Level")
        private String level;

        private DetailResult(Builder builder) {
            this.confidence = builder.confidence;
            this.description = builder.description;
            this.ext = builder.ext;
            this.label = builder.label;
            this.level = builder.level;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DetailResult create() {
            return builder().build();
        }

        /**
         * @return confidence
         */
        public Float getConfidence() {
            return this.confidence;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return ext
         */
        public Object getExt() {
            return this.ext;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return level
         */
        public String getLevel() {
            return this.level;
        }

        public static final class Builder {
            private Float confidence; 
            private String description; 
            private Object ext; 
            private String label; 
            private String level; 

            private Builder() {
            } 

            private Builder(DetailResult model) {
                this.confidence = model.confidence;
                this.description = model.description;
                this.ext = model.ext;
                this.label = model.label;
                this.level = model.level;
            } 

            /**
             * <p>The confidence score. Valid values: 0 to 100. The score is accurate to two decimal places.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder confidence(Float confidence) {
                this.confidence = confidence;
                return this;
            }

            /**
             * <p>The label description.</p>
             * 
             * <strong>example:</strong>
             * <p>Advertisement</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The extended information of the detection result.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder ext(Object ext) {
                this.ext = ext;
                return this;
            }

            /**
             * <p>The label.</p>
             * 
             * <strong>example:</strong>
             * <p>ad</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The risk level. Valid values:</p>
             * <ul>
             * <li>high: High risk. If a custom dictionary is hit, the risk level defaults to high.</li>
             * <li>medium: Medium risk.</li>
             * <li>low: Low risk.</li>
             * <li>none: No risk detected.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>loose</p>
             */
            public Builder level(String level) {
                this.level = level;
                return this;
            }

            public DetailResult build() {
                return new DetailResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link MultiModalGuardAsyncResultResponseBody} extends {@link TeaModel}
     *
     * <p>MultiModalGuardAsyncResultResponseBody</p>
     */
    public static class FramesDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Level")
        private String level;

        @com.aliyun.core.annotation.NameInMap("Result")
        private java.util.List<DetailResult> result;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private FramesDetail(Builder builder) {
            this.level = builder.level;
            this.result = builder.result;
            this.suggestion = builder.suggestion;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FramesDetail create() {
            return builder().build();
        }

        /**
         * @return level
         */
        public String getLevel() {
            return this.level;
        }

        /**
         * @return result
         */
        public java.util.List<DetailResult> getResult() {
            return this.result;
        }

        /**
         * @return suggestion
         */
        public String getSuggestion() {
            return this.suggestion;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String level; 
            private java.util.List<DetailResult> result; 
            private String suggestion; 
            private String type; 

            private Builder() {
            } 

            private Builder(FramesDetail model) {
                this.level = model.level;
                this.result = model.result;
                this.suggestion = model.suggestion;
                this.type = model.type;
            } 

            /**
             * <p>The risk level. Valid values:</p>
             * <ul>
             * <li>high: High risk. If a custom dictionary is hit, the risk level defaults to high.</li>
             * <li>medium: Medium risk.</li>
             * <li>low: Low risk.</li>
             * <li>none: No risk detected.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>low</p>
             */
            public Builder level(String level) {
                this.level = level;
                return this;
            }

            /**
             * <p>The detection result.</p>
             */
            public Builder result(java.util.List<DetailResult> result) {
                this.result = result;
                return this;
            }

            /**
             * <p>The moderation suggestion.</p>
             * <ul>
             * <li>block: Block.</li>
             * <li>pass: Pass.</li>
             * <li>watch: Watch.</li>
             * <li>mask: Mask.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>watch</p>
             */
            public Builder suggestion(String suggestion) {
                this.suggestion = suggestion;
                return this;
            }

            /**
             * <p>The detection type. Valid values:</p>
             * <ul>
             * <li>contentModeration: Content compliance detection.</li>
             * <li>promptAttack: Prompt attack detection.</li>
             * <li>sensitiveData: Sensitive content detection.</li>
             * <li>modelHallucination: Model hallucination.</li>
             * <li>maliciousFile: Malicious file detection.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>contentModeration</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public FramesDetail build() {
                return new FramesDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link MultiModalGuardAsyncResultResponseBody} extends {@link TeaModel}
     *
     * <p>MultiModalGuardAsyncResultResponseBody</p>
     */
    public static class Frames extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Detail")
        private java.util.List<FramesDetail> detail;

        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private Integer errorCode;

        @com.aliyun.core.annotation.NameInMap("ErrorMsg")
        private String errorMsg;

        @com.aliyun.core.annotation.NameInMap("Offset")
        private Float offset;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        @com.aliyun.core.annotation.NameInMap("Timestamp")
        private Long timestamp;

        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        private Frames(Builder builder) {
            this.detail = builder.detail;
            this.errorCode = builder.errorCode;
            this.errorMsg = builder.errorMsg;
            this.offset = builder.offset;
            this.suggestion = builder.suggestion;
            this.timestamp = builder.timestamp;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Frames create() {
            return builder().build();
        }

        /**
         * @return detail
         */
        public java.util.List<FramesDetail> getDetail() {
            return this.detail;
        }

        /**
         * @return errorCode
         */
        public Integer getErrorCode() {
            return this.errorCode;
        }

        /**
         * @return errorMsg
         */
        public String getErrorMsg() {
            return this.errorMsg;
        }

        /**
         * @return offset
         */
        public Float getOffset() {
            return this.offset;
        }

        /**
         * @return suggestion
         */
        public String getSuggestion() {
            return this.suggestion;
        }

        /**
         * @return timestamp
         */
        public Long getTimestamp() {
            return this.timestamp;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private java.util.List<FramesDetail> detail; 
            private Integer errorCode; 
            private String errorMsg; 
            private Float offset; 
            private String suggestion; 
            private Long timestamp; 
            private String url; 

            private Builder() {
            } 

            private Builder(Frames model) {
                this.detail = model.detail;
                this.errorCode = model.errorCode;
                this.errorMsg = model.errorMsg;
                this.offset = model.offset;
                this.suggestion = model.suggestion;
                this.timestamp = model.timestamp;
                this.url = model.url;
            } 

            /**
             * <p>The list of detection results.</p>
             */
            public Builder detail(java.util.List<FramesDetail> detail) {
                this.detail = detail;
                return this;
            }

            /**
             * <p>The error code.</p>
             * 
             * <strong>example:</strong>
             * <p>401</p>
             */
            public Builder errorCode(Integer errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The error message.</p>
             * 
             * <strong>example:</strong>
             * <p>parameter invalid</p>
             */
            public Builder errorMsg(String errorMsg) {
                this.errorMsg = errorMsg;
                return this;
            }

            /**
             * <p>The frame capture position.</p>
             * 
             * <strong>example:</strong>
             * <p>1.5</p>
             */
            public Builder offset(Float offset) {
                this.offset = offset;
                return this;
            }

            /**
             * <p>The moderation suggestion.</p>
             * <ul>
             * <li>block: Block.</li>
             * <li>pass: Pass.</li>
             * <li>watch: Watch.</li>
             * <li>mask: Mask.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>block</p>
             */
            public Builder suggestion(String suggestion) {
                this.suggestion = suggestion;
                return this;
            }

            /**
             * <p>The absolute timestamp, in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1684559739000</p>
             */
            public Builder timestamp(Long timestamp) {
                this.timestamp = timestamp;
                return this;
            }

            /**
             * <p>The temporary URL of the segment.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://xxx.jpeg">https://xxx.jpeg</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public Frames build() {
                return new Frames(this);
            } 

        } 

    }
    /**
     * 
     * {@link MultiModalGuardAsyncResultResponseBody} extends {@link TeaModel}
     *
     * <p>MultiModalGuardAsyncResultResponseBody</p>
     */
    public static class FrameResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Frames")
        private java.util.List<Frames> frames;

        @com.aliyun.core.annotation.NameInMap("SliceNum")
        private Integer sliceNum;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        private FrameResult(Builder builder) {
            this.frames = builder.frames;
            this.sliceNum = builder.sliceNum;
            this.suggestion = builder.suggestion;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FrameResult create() {
            return builder().build();
        }

        /**
         * @return frames
         */
        public java.util.List<Frames> getFrames() {
            return this.frames;
        }

        /**
         * @return sliceNum
         */
        public Integer getSliceNum() {
            return this.sliceNum;
        }

        /**
         * @return suggestion
         */
        public String getSuggestion() {
            return this.suggestion;
        }

        public static final class Builder {
            private java.util.List<Frames> frames; 
            private Integer sliceNum; 
            private String suggestion; 

            private Builder() {
            } 

            private Builder(FrameResult model) {
                this.frames = model.frames;
                this.sliceNum = model.sliceNum;
                this.suggestion = model.suggestion;
            } 

            /**
             * <p>The frame detection results.</p>
             */
            public Builder frames(java.util.List<Frames> frames) {
                this.frames = frames;
                return this;
            }

            /**
             * <p>The number of segments.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder sliceNum(Integer sliceNum) {
                this.sliceNum = sliceNum;
                return this;
            }

            /**
             * <p>The moderation suggestion.</p>
             * <ul>
             * <li>block: Block.</li>
             * <li>pass: Pass.</li>
             * <li>watch: Watch.</li>
             * <li>mask: Mask.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>pass</p>
             */
            public Builder suggestion(String suggestion) {
                this.suggestion = suggestion;
                return this;
            }

            public FrameResult build() {
                return new FrameResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link MultiModalGuardAsyncResultResponseBody} extends {@link TeaModel}
     *
     * <p>MultiModalGuardAsyncResultResponseBody</p>
     */
    public static class RedactionSegments extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EndFrame")
        private Long endFrame;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private Double endTime;

        @com.aliyun.core.annotation.NameInMap("SegmentId")
        private String segmentId;

        @com.aliyun.core.annotation.NameInMap("StartFrame")
        private Long startFrame;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private Double startTime;

        private RedactionSegments(Builder builder) {
            this.endFrame = builder.endFrame;
            this.endTime = builder.endTime;
            this.segmentId = builder.segmentId;
            this.startFrame = builder.startFrame;
            this.startTime = builder.startTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RedactionSegments create() {
            return builder().build();
        }

        /**
         * @return endFrame
         */
        public Long getEndFrame() {
            return this.endFrame;
        }

        /**
         * @return endTime
         */
        public Double getEndTime() {
            return this.endTime;
        }

        /**
         * @return segmentId
         */
        public String getSegmentId() {
            return this.segmentId;
        }

        /**
         * @return startFrame
         */
        public Long getStartFrame() {
            return this.startFrame;
        }

        /**
         * @return startTime
         */
        public Double getStartTime() {
            return this.startTime;
        }

        public static final class Builder {
            private Long endFrame; 
            private Double endTime; 
            private String segmentId; 
            private Long startFrame; 
            private Double startTime; 

            private Builder() {
            } 

            private Builder(RedactionSegments model) {
                this.endFrame = model.endFrame;
                this.endTime = model.endTime;
                this.segmentId = model.segmentId;
                this.startFrame = model.startFrame;
                this.startTime = model.startTime;
            } 

            /**
             * <p>The end frame number of the redaction segment.</p>
             * 
             * <strong>example:</strong>
             * <p>883</p>
             */
            public Builder endFrame(Long endFrame) {
                this.endFrame = endFrame;
                return this;
            }

            /**
             * <p>The end time of the redaction segment in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>29.0</p>
             */
            public Builder endTime(Double endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The ID of the redaction segment.</p>
             * 
             * <strong>example:</strong>
             * <p>seg_0001</p>
             */
            public Builder segmentId(String segmentId) {
                this.segmentId = segmentId;
                return this;
            }

            /**
             * <p>The start frame number of the redaction segment.</p>
             * 
             * <strong>example:</strong>
             * <p>853</p>
             */
            public Builder startFrame(Long startFrame) {
                this.startFrame = startFrame;
                return this;
            }

            /**
             * <p>The start time of the redaction segment in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>28.0</p>
             */
            public Builder startTime(Double startTime) {
                this.startTime = startTime;
                return this;
            }

            public RedactionSegments build() {
                return new RedactionSegments(this);
            } 

        } 

    }
    /**
     * 
     * {@link MultiModalGuardAsyncResultResponseBody} extends {@link TeaModel}
     *
     * <p>MultiModalGuardAsyncResultResponseBody</p>
     */
    public static class Video extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Fps")
        private Integer fps;

        private Video(Builder builder) {
            this.fps = builder.fps;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Video create() {
            return builder().build();
        }

        /**
         * @return fps
         */
        public Integer getFps() {
            return this.fps;
        }

        public static final class Builder {
            private Integer fps; 

            private Builder() {
            } 

            private Builder(Video model) {
                this.fps = model.fps;
            } 

            /**
             * <p>The frames per second (FPS) of the video.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder fps(Integer fps) {
                this.fps = fps;
                return this;
            }

            public Video build() {
                return new Video(this);
            } 

        } 

    }
    /**
     * 
     * {@link MultiModalGuardAsyncResultResponseBody} extends {@link TeaModel}
     *
     * <p>MultiModalGuardAsyncResultResponseBody</p>
     */
    public static class RedactResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ProcessType")
        private String processType;

        @com.aliyun.core.annotation.NameInMap("RedactionSegments")
        private java.util.List<RedactionSegments> redactionSegments;

        @com.aliyun.core.annotation.NameInMap("ResultOssBucketName")
        private String resultOssBucketName;

        @com.aliyun.core.annotation.NameInMap("ResultOssObjectName")
        private String resultOssObjectName;

        @com.aliyun.core.annotation.NameInMap("ResultOssRegionId")
        private String resultOssRegionId;

        @com.aliyun.core.annotation.NameInMap("ResultUrl")
        private String resultUrl;

        @com.aliyun.core.annotation.NameInMap("SourceUrl")
        private String sourceUrl;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Video")
        private Video video;

        private RedactResult(Builder builder) {
            this.processType = builder.processType;
            this.redactionSegments = builder.redactionSegments;
            this.resultOssBucketName = builder.resultOssBucketName;
            this.resultOssObjectName = builder.resultOssObjectName;
            this.resultOssRegionId = builder.resultOssRegionId;
            this.resultUrl = builder.resultUrl;
            this.sourceUrl = builder.sourceUrl;
            this.status = builder.status;
            this.video = builder.video;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RedactResult create() {
            return builder().build();
        }

        /**
         * @return processType
         */
        public String getProcessType() {
            return this.processType;
        }

        /**
         * @return redactionSegments
         */
        public java.util.List<RedactionSegments> getRedactionSegments() {
            return this.redactionSegments;
        }

        /**
         * @return resultOssBucketName
         */
        public String getResultOssBucketName() {
            return this.resultOssBucketName;
        }

        /**
         * @return resultOssObjectName
         */
        public String getResultOssObjectName() {
            return this.resultOssObjectName;
        }

        /**
         * @return resultOssRegionId
         */
        public String getResultOssRegionId() {
            return this.resultOssRegionId;
        }

        /**
         * @return resultUrl
         */
        public String getResultUrl() {
            return this.resultUrl;
        }

        /**
         * @return sourceUrl
         */
        public String getSourceUrl() {
            return this.sourceUrl;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return video
         */
        public Video getVideo() {
            return this.video;
        }

        public static final class Builder {
            private String processType; 
            private java.util.List<RedactionSegments> redactionSegments; 
            private String resultOssBucketName; 
            private String resultOssObjectName; 
            private String resultOssRegionId; 
            private String resultUrl; 
            private String sourceUrl; 
            private String status; 
            private Video video; 

            private Builder() {
            } 

            private Builder(RedactResult model) {
                this.processType = model.processType;
                this.redactionSegments = model.redactionSegments;
                this.resultOssBucketName = model.resultOssBucketName;
                this.resultOssObjectName = model.resultOssObjectName;
                this.resultOssRegionId = model.resultOssRegionId;
                this.resultUrl = model.resultUrl;
                this.sourceUrl = model.sourceUrl;
                this.status = model.status;
                this.video = model.video;
            } 

            /**
             * <p>The processing type.</p>
             * 
             * <strong>example:</strong>
             * <p>faceBlur</p>
             */
            public Builder processType(String processType) {
                this.processType = processType;
                return this;
            }

            /**
             * <p>The list of specific time periods for masking. If the storage budget is exceeded, the earlier prefixes are retained.</p>
             */
            public Builder redactionSegments(java.util.List<RedactionSegments> redactionSegments) {
                this.redactionSegments = redactionSegments;
                return this;
            }

            /**
             * <p>The name of the OSS bucket that stores the redacted object.</p>
             * 
             * <strong>example:</strong>
             * <p>test_bucket</p>
             */
            public Builder resultOssBucketName(String resultOssBucketName) {
                this.resultOssBucketName = resultOssBucketName;
                return this;
            }

            /**
             * <p>The name of the redacted OSS object.</p>
             * 
             * <strong>example:</strong>
             * <p>video.mp4</p>
             */
            public Builder resultOssObjectName(String resultOssObjectName) {
                this.resultOssObjectName = resultOssObjectName;
                return this;
            }

            /**
             * <p>The region of the redacted OSS object.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai</p>
             */
            public Builder resultOssRegionId(String resultOssRegionId) {
                this.resultOssRegionId = resultOssRegionId;
                return this;
            }

            /**
             * <p>The temporary URL of the redacted object.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://XX">https://XX</a></p>
             */
            public Builder resultUrl(String resultUrl) {
                this.resultUrl = resultUrl;
                return this;
            }

            /**
             * <p>The URL before redaction.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://XX">https://XX</a></p>
             */
            public Builder sourceUrl(String sourceUrl) {
                this.sourceUrl = sourceUrl;
                return this;
            }

            /**
             * <p>The status.</p>
             * 
             * <strong>example:</strong>
             * <p>success</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The media information of the redacted output. This field is returned only when the measured frame rate is valid.</p>
             */
            public Builder video(Video video) {
                this.video = video;
                return this;
            }

            public RedactResult build() {
                return new RedactResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link MultiModalGuardAsyncResultResponseBody} extends {@link TeaModel}
     *
     * <p>MultiModalGuardAsyncResultResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AudioResult")
        private AudioResult audioResult;

        @com.aliyun.core.annotation.NameInMap("DataId")
        private String dataId;

        @com.aliyun.core.annotation.NameInMap("FrameResult")
        private FrameResult frameResult;

        @com.aliyun.core.annotation.NameInMap("LiveId")
        private String liveId;

        @com.aliyun.core.annotation.NameInMap("RedactResult")
        private RedactResult redactResult;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        private String taskId;

        private Data(Builder builder) {
            this.audioResult = builder.audioResult;
            this.dataId = builder.dataId;
            this.frameResult = builder.frameResult;
            this.liveId = builder.liveId;
            this.redactResult = builder.redactResult;
            this.suggestion = builder.suggestion;
            this.taskId = builder.taskId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return audioResult
         */
        public AudioResult getAudioResult() {
            return this.audioResult;
        }

        /**
         * @return dataId
         */
        public String getDataId() {
            return this.dataId;
        }

        /**
         * @return frameResult
         */
        public FrameResult getFrameResult() {
            return this.frameResult;
        }

        /**
         * @return liveId
         */
        public String getLiveId() {
            return this.liveId;
        }

        /**
         * @return redactResult
         */
        public RedactResult getRedactResult() {
            return this.redactResult;
        }

        /**
         * @return suggestion
         */
        public String getSuggestion() {
            return this.suggestion;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        public static final class Builder {
            private AudioResult audioResult; 
            private String dataId; 
            private FrameResult frameResult; 
            private String liveId; 
            private RedactResult redactResult; 
            private String suggestion; 
            private String taskId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.audioResult = model.audioResult;
                this.dataId = model.dataId;
                this.frameResult = model.frameResult;
                this.liveId = model.liveId;
                this.redactResult = model.redactResult;
                this.suggestion = model.suggestion;
                this.taskId = model.taskId;
            } 

            /**
             * <p>The audio moderation segment results.</p>
             */
            public Builder audioResult(AudioResult audioResult) {
                this.audioResult = audioResult;
                return this;
            }

            /**
             * <p>The value of the dataId parameter passed in the API request. This field is not returned if the parameter is not passed in the request.</p>
             * 
             * <strong>example:</strong>
             * <p>data1234</p>
             */
            public Builder dataId(String dataId) {
                this.dataId = dataId;
                return this;
            }

            /**
             * <p>The list of video frame capture results.</p>
             */
            public Builder frameResult(FrameResult frameResult) {
                this.frameResult = frameResult;
                return this;
            }

            /**
             * <p>The unique ID of the live stream.</p>
             * 
             * <strong>example:</strong>
             * <p>liveId</p>
             */
            public Builder liveId(String liveId) {
                this.liveId = liveId;
                return this;
            }

            /**
             * <p>The data redaction result.</p>
             */
            public Builder redactResult(RedactResult redactResult) {
                this.redactResult = redactResult;
                return this;
            }

            /**
             * <p>The suggestion.</p>
             * <ul>
             * <li>block: Block.</li>
             * <li>pass: Pass.</li>
             * <li>watch: Watch.</li>
             * <li>mask: Mask.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>pass</p>
             */
            public Builder suggestion(String suggestion) {
                this.suggestion = suggestion;
                return this;
            }

            /**
             * <p>The task ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vi_f_xxx</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
