// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.vod20170321.models;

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
 * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
 *
 * <p>GetAIMediaAuditJobResponseBody</p>
 */
public class GetAIMediaAuditJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MediaAuditJob")
    private MediaAuditJob mediaAuditJob;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetAIMediaAuditJobResponseBody(Builder builder) {
        this.mediaAuditJob = builder.mediaAuditJob;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAIMediaAuditJobResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return mediaAuditJob
     */
    public MediaAuditJob getMediaAuditJob() {
        return this.mediaAuditJob;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private MediaAuditJob mediaAuditJob; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetAIMediaAuditJobResponseBody model) {
            this.mediaAuditJob = model.mediaAuditJob;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The automated review job information.</p>
         */
        public Builder mediaAuditJob(MediaAuditJob mediaAuditJob) {
            this.mediaAuditJob = mediaAuditJob;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>EAA3E96A-02E2-41*****85-08E1D568ED3A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetAIMediaAuditJobResponseBody build() {
            return new GetAIMediaAuditJobResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class AudioResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("Scene")
        private String scene;

        @com.aliyun.core.annotation.NameInMap("Score")
        private String score;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        private AudioResult(Builder builder) {
            this.label = builder.label;
            this.scene = builder.scene;
            this.score = builder.score;
            this.suggestion = builder.suggestion;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AudioResult create() {
            return builder().build();
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return scene
         */
        public String getScene() {
            return this.scene;
        }

        /**
         * @return score
         */
        public String getScore() {
            return this.score;
        }

        /**
         * @return suggestion
         */
        public String getSuggestion() {
            return this.suggestion;
        }

        public static final class Builder {
            private String label; 
            private String scene; 
            private String score; 
            private String suggestion; 

            private Builder() {
            } 

            private Builder(AudioResult model) {
                this.label = model.label;
                this.scene = model.scene;
                this.score = model.score;
                this.suggestion = model.suggestion;
            } 

            /**
             * <p>The review result category. Valid values:</p>
             * <ul>
             * <li><strong>normal</strong>: Normal.</li>
             * <li><strong>spam</strong>: Spam content.</li>
             * <li><strong>ad</strong>: Ad.</li>
             * <li><strong>politics</strong>: Political content.</li>
             * <li><strong>terrorism</strong>: Terrorist content.</li>
             * <li><strong>abuse</strong>: Abuse.</li>
             * <li><strong>porn</strong>: Pornographic content.</li>
             * <li><strong>flood</strong>: Spam flooding.</li>
             * <li><strong>contraband</strong>: Contraband.</li>
             * <li><strong>meaningless</strong>: Meaningless.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>normal</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The review scene. Fixed value: <strong>antispam</strong>.</p>
             * 
             * <strong>example:</strong>
             * <p>antispam</p>
             */
            public Builder scene(String scene) {
                this.scene = scene;
                return this;
            }

            /**
             * <p>The result score.</p>
             * 
             * <strong>example:</strong>
             * <p>99.91</p>
             */
            public Builder score(String score) {
                this.score = score;
                return this;
            }

            /**
             * <p>The review result suggestion. Valid values:</p>
             * <ul>
             * <li><strong>block</strong>: Violation.</li>
             * <li><strong>review</strong>: Suspected.</li>
             * <li><strong>pass</strong>: Passed.</li>
             * </ul>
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
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class Result extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("Scene")
        private String scene;

        @com.aliyun.core.annotation.NameInMap("Score")
        private String score;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        private Result(Builder builder) {
            this.label = builder.label;
            this.scene = builder.scene;
            this.score = builder.score;
            this.suggestion = builder.suggestion;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Result create() {
            return builder().build();
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return scene
         */
        public String getScene() {
            return this.scene;
        }

        /**
         * @return score
         */
        public String getScore() {
            return this.score;
        }

        /**
         * @return suggestion
         */
        public String getSuggestion() {
            return this.suggestion;
        }

        public static final class Builder {
            private String label; 
            private String scene; 
            private String score; 
            private String suggestion; 

            private Builder() {
            } 

            private Builder(Result model) {
                this.label = model.label;
                this.scene = model.scene;
                this.score = model.score;
                this.suggestion = model.suggestion;
            } 

            /**
             * <p>The review result category.</p>
             * <p>When the scene is <strong>porn</strong>, valid values:</p>
             * <ul>
             * <li><strong>porn</strong>: Pornographic.</li>
             * <li><strong>sexy</strong>: Sexy.</li>
             * <li><strong>normal</strong>: Normal.</li>
             * </ul>
             * <p>When the scene is <strong>terrorism</strong>, valid values:</p>
             * <ul>
             * <li><strong>normal</strong>: Normal.</li>
             * <li><strong>bloody</strong>: Bloody.</li>
             * <li><strong>explosion</strong>: Explosion and smoke.</li>
             * <li><strong>outfit</strong>: Special outfit.</li>
             * <li><strong>logo</strong>: Special logo.</li>
             * <li><strong>weapon</strong>: Weapon.</li>
             * <li><strong>politics</strong>: Political content.</li>
             * <li><strong>violence</strong>: Violence.</li>
             * <li><strong>crowd</strong>: Crowd gathering.</li>
             * <li><strong>parade</strong>: Parade.</li>
             * <li><strong>carcrash</strong>: Car crash scene.</li>
             * <li><strong>flag</strong>: Flag.</li>
             * <li><strong>location</strong>: Landmark.</li>
             * <li><strong>others</strong>: Others.</li>
             * </ul>
             * <p>When the scene is <strong>ad</strong>, valid values:</p>
             * <ul>
             * <li><strong>normal</strong>: Normal.</li>
             * <li><strong>ad</strong>: Other ads.</li>
             * <li><strong>politics</strong>: Text containing political content.</li>
             * <li><strong>porn</strong>: Text containing pornographic content.</li>
             * <li><strong>abuse</strong>: Text containing abusive content.</li>
             * <li><strong>terrorism</strong>: Text containing terrorist content.</li>
             * <li><strong>contraband</strong>: Text containing contraband content.</li>
             * <li><strong>spam</strong>: Text containing other spam content.</li>
             * <li><strong>npx</strong>: Nuisance ad.</li>
             * <li><strong>qrcode</strong>: QR code included.</li>
             * <li><strong>programCode</strong>: Mini program code included.</li>
             * </ul>
             * <p>When the scene is <strong>live</strong>, valid values:</p>
             * <ul>
             * <li><strong>normal</strong>: Normal.</li>
             * <li><strong>meaningless</strong>: No content in the image, such as a black or white screen.</li>
             * <li><strong>PIP</strong>: Picture-in-Picture (PiP).</li>
             * <li><strong>smoking</strong>: Smoking.</li>
             * <li><strong>drivelive</strong>: In-car live streaming.</li>
             * </ul>
             * <p>When the scene is <strong>logo</strong>, valid values:</p>
             * <ul>
             * <li><strong>normal</strong>: Normal.</li>
             * <li><strong>TV</strong>: Controlled logo included.</li>
             * <li><strong>trademark</strong>: Trademark included.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>porn</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The review scene. Valid values:</p>
             * <ul>
             * <li><strong>porn</strong>: Pornography detection.</li>
             * <li><strong>terrorism</strong>: Terrorist and political content detection.</li>
             * <li><strong>ad</strong>: Image and text violation detection.</li>
             * <li><strong>live</strong>: Undesirable scene detection.</li>
             * <li><strong>logo</strong>: Image logo detection.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>porn</p>
             */
            public Builder scene(String scene) {
                this.scene = scene;
                return this;
            }

            /**
             * <p>The score of the image that hits the label. Valid values: <code>[0, 100]</code>. The score indicates the probability that the image belongs to the corresponding label category. A higher score indicates higher accuracy.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder score(String score) {
                this.score = score;
                return this;
            }

            /**
             * <p>The review result suggestion. Valid values:</p>
             * <ul>
             * <li><strong>block</strong>: Violation.</li>
             * <li><strong>review</strong>: Suspected.</li>
             * <li><strong>pass</strong>: Passed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>pass</p>
             */
            public Builder suggestion(String suggestion) {
                this.suggestion = suggestion;
                return this;
            }

            public Result build() {
                return new Result(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class ImageResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("Result")
        private java.util.List<Result> result;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        private ImageResult(Builder builder) {
            this.label = builder.label;
            this.result = builder.result;
            this.suggestion = builder.suggestion;
            this.type = builder.type;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ImageResult create() {
            return builder().build();
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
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

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String label; 
            private java.util.List<Result> result; 
            private String suggestion; 
            private String type; 
            private String url; 

            private Builder() {
            } 

            private Builder(ImageResult model) {
                this.label = model.label;
                this.result = model.result;
                this.suggestion = model.suggestion;
                this.type = model.type;
                this.url = model.url;
            } 

            /**
             * <p>The image review result category. Multiple values are separated by commas (,). Valid values:</p>
             * <ul>
             * <li><strong>porn</strong>: Pornographic content.</li>
             * <li><strong>terrorism</strong>: Terrorist and political content.</li>
             * <li><strong>ad</strong>: Image and text violation.</li>
             * <li><strong>live</strong>: Undesirable scene.</li>
             * <li><strong>logo</strong>: Image logo.</li>
             * <li><strong>normal</strong>: Normal.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>normal</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The image review result details.</p>
             */
            public Builder result(java.util.List<Result> result) {
                this.result = result;
                return this;
            }

            /**
             * <p>The review result suggestion. Valid values:</p>
             * <ul>
             * <li><strong>block</strong>: Violation.</li>
             * <li><strong>review</strong>: Suspected.</li>
             * <li><strong>pass</strong>: Passed.</li>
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
             * <p>The image category. Valid value: <strong>cover</strong> (thumbnail).</p>
             * 
             * <strong>example:</strong>
             * <p>cover</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The URL of the image.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://www.test.com/****.jpg">http://www.test.com/****.jpg</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public ImageResult build() {
                return new ImageResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class TextResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("Scene")
        private String scene;

        @com.aliyun.core.annotation.NameInMap("Score")
        private String score;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private TextResult(Builder builder) {
            this.content = builder.content;
            this.label = builder.label;
            this.scene = builder.scene;
            this.score = builder.score;
            this.suggestion = builder.suggestion;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TextResult create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return scene
         */
        public String getScene() {
            return this.scene;
        }

        /**
         * @return score
         */
        public String getScore() {
            return this.score;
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
            private String content; 
            private String label; 
            private String scene; 
            private String score; 
            private String suggestion; 
            private String type; 

            private Builder() {
            } 

            private Builder(TextResult model) {
                this.content = model.content;
                this.label = model.label;
                this.scene = model.scene;
                this.score = model.score;
                this.suggestion = model.suggestion;
                this.type = model.type;
            } 

            /**
             * <p>The text content.</p>
             * 
             * <strong>example:</strong>
             * <p>Test</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The review result category. Valid values:</p>
             * <ul>
             * <li><strong>spam</strong>: Spam content.</li>
             * <li><strong>ad</strong>: Ad.</li>
             * <li><strong>abuse</strong>: Abuse.</li>
             * <li><strong>flood</strong>: Spam flooding.</li>
             * <li><strong>contraband</strong>: Contraband.</li>
             * <li><strong>meaningless</strong>: Meaningless.</li>
             * <li><strong>normal</strong>: Normal.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ad</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The review scene. Fixed value: <strong>antispam</strong>.</p>
             * 
             * <strong>example:</strong>
             * <p>antispam</p>
             */
            public Builder scene(String scene) {
                this.scene = scene;
                return this;
            }

            /**
             * <p>The score of the image that hits the label. Valid values: <code>[0, 100]</code>. The score indicates the probability that the image belongs to the corresponding label category. A higher score indicates higher accuracy.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder score(String score) {
                this.score = score;
                return this;
            }

            /**
             * <p>The review result suggestion. Valid values:</p>
             * <ul>
             * <li><strong>block</strong>: Violation.</li>
             * <li><strong>review</strong>: Suspected.</li>
             * <li><strong>pass</strong>: Passed.</li>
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
             * <p>The text categorization. Valid value: <strong>title</strong> (title).</p>
             * 
             * <strong>example:</strong>
             * <p>title</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public TextResult build() {
                return new TextResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class CounterList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Integer count;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        private CounterList(Builder builder) {
            this.count = builder.count;
            this.label = builder.label;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CounterList create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Integer getCount() {
            return this.count;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        public static final class Builder {
            private Integer count; 
            private String label; 

            private Builder() {
            } 

            private Builder(CounterList model) {
                this.count = model.count;
                this.label = model.label;
            } 

            /**
             * <p>The number of video snapshots.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The ad review result category. Valid values:</p>
             * <ul>
             * <li><strong>normal</strong>: Normal.</li>
             * <li><strong>ad</strong>: Other ads.</li>
             * <li><strong>politics</strong>: Text containing political content.</li>
             * <li><strong>porn</strong>: Text containing pornographic content.</li>
             * <li><strong>abuse</strong>: Text containing abusive content.</li>
             * <li><strong>terrorism</strong>: Text containing terrorist content.</li>
             * <li><strong>contraband</strong>: Text containing contraband content.</li>
             * <li><strong>spam</strong>: Text containing other spam content.</li>
             * <li><strong>npx</strong>: Nuisance ad.</li>
             * <li><strong>qrcode</strong>: QR code included.</li>
             * <li><strong>programCode</strong>: Mini program code included.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ad</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            public CounterList build() {
                return new CounterList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class TopList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("Score")
        private String score;

        @com.aliyun.core.annotation.NameInMap("Timestamp")
        private String timestamp;

        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        private TopList(Builder builder) {
            this.label = builder.label;
            this.score = builder.score;
            this.timestamp = builder.timestamp;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TopList create() {
            return builder().build();
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return score
         */
        public String getScore() {
            return this.score;
        }

        /**
         * @return timestamp
         */
        public String getTimestamp() {
            return this.timestamp;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String label; 
            private String score; 
            private String timestamp; 
            private String url; 

            private Builder() {
            } 

            private Builder(TopList model) {
                this.label = model.label;
                this.score = model.score;
                this.timestamp = model.timestamp;
                this.url = model.url;
            } 

            /**
             * <p>The ad review result category. Valid values:</p>
             * <ul>
             * <li><strong>normal</strong>: Normal.</li>
             * <li><strong>ad</strong>: Other ads.</li>
             * <li><strong>politics</strong>: Text containing political content.</li>
             * <li><strong>porn</strong>: Text containing pornographic content.</li>
             * <li><strong>abuse</strong>: Text containing abusive content.</li>
             * <li><strong>terrorism</strong>: Text containing terrorist content.</li>
             * <li><strong>contraband</strong>: Text containing contraband content.</li>
             * <li><strong>spam</strong>: Text containing other spam content.</li>
             * <li><strong>npx</strong>: Nuisance ad.</li>
             * <li><strong>qrcode</strong>: QR code included.</li>
             * <li><strong>programCode</strong>: Mini program code included.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ad</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The score of the video snapshot that hits the label.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder score(String score) {
                this.score = score;
                return this;
            }

            /**
             * <p>The position of the video snapshot in the video. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>500</p>
             */
            public Builder timestamp(String timestamp) {
                this.timestamp = timestamp;
                return this;
            }

            /**
             * <p>The URL of the video snapshot.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://temp-testbucket.oss-cn-shanghai.aliyuncs.com/aivideocensor/****.jpg">http://temp-testbucket.oss-cn-shanghai.aliyuncs.com/aivideocensor/****.jpg</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public TopList build() {
                return new TopList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class AdResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AverageScore")
        private String averageScore;

        @com.aliyun.core.annotation.NameInMap("CounterList")
        private java.util.List<CounterList> counterList;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("MaxScore")
        private String maxScore;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        @com.aliyun.core.annotation.NameInMap("TopList")
        private java.util.List<TopList> topList;

        private AdResult(Builder builder) {
            this.averageScore = builder.averageScore;
            this.counterList = builder.counterList;
            this.label = builder.label;
            this.maxScore = builder.maxScore;
            this.suggestion = builder.suggestion;
            this.topList = builder.topList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AdResult create() {
            return builder().build();
        }

        /**
         * @return averageScore
         */
        public String getAverageScore() {
            return this.averageScore;
        }

        /**
         * @return counterList
         */
        public java.util.List<CounterList> getCounterList() {
            return this.counterList;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return maxScore
         */
        public String getMaxScore() {
            return this.maxScore;
        }

        /**
         * @return suggestion
         */
        public String getSuggestion() {
            return this.suggestion;
        }

        /**
         * @return topList
         */
        public java.util.List<TopList> getTopList() {
            return this.topList;
        }

        public static final class Builder {
            private String averageScore; 
            private java.util.List<CounterList> counterList; 
            private String label; 
            private String maxScore; 
            private String suggestion; 
            private java.util.List<TopList> topList; 

            private Builder() {
            } 

            private Builder(AdResult model) {
                this.averageScore = model.averageScore;
                this.counterList = model.counterList;
                this.label = model.label;
                this.maxScore = model.maxScore;
                this.suggestion = model.suggestion;
                this.topList = model.topList;
            } 

            /**
             * <p>The average score of the ad review result.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder averageScore(String averageScore) {
                this.averageScore = averageScore;
                return this;
            }

            /**
             * <p>The categories of the review results and the number of video snapshots for each category.</p>
             */
            public Builder counterList(java.util.List<CounterList> counterList) {
                this.counterList = counterList;
                return this;
            }

            /**
             * <p>The ad review result category. Valid values:</p>
             * <ul>
             * <li><strong>normal</strong>: Normal.</li>
             * <li><strong>ad</strong>: Other ads.</li>
             * <li><strong>politics</strong>: Text containing political content.</li>
             * <li><strong>porn</strong>: Text containing pornographic content.</li>
             * <li><strong>abuse</strong>: Text containing abusive content.</li>
             * <li><strong>terrorism</strong>: Text containing terrorist content.</li>
             * <li><strong>contraband</strong>: Text containing contraband content.</li>
             * <li><strong>spam</strong>: Text containing other spam content.</li>
             * <li><strong>npx</strong>: Nuisance ad.</li>
             * <li><strong>qrcode</strong>: QR code included.</li>
             * <li><strong>programCode</strong>: Mini program code included.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ad</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The highest review score.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder maxScore(String maxScore) {
                this.maxScore = maxScore;
                return this;
            }

            /**
             * <p>The review result suggestion. Valid values:</p>
             * <ul>
             * <li><strong>block</strong>: Violation.</li>
             * <li><strong>review</strong>: Suspected.</li>
             * <li><strong>pass</strong>: Passed.</li>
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
             * <p>The information about the video snapshots with the highest scores under the hit label.</p>
             */
            public Builder topList(java.util.List<TopList> topList) {
                this.topList = topList;
                return this;
            }

            public AdResult build() {
                return new AdResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class GreenEnhancedResultCounterList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Integer count;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        private GreenEnhancedResultCounterList(Builder builder) {
            this.count = builder.count;
            this.label = builder.label;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GreenEnhancedResultCounterList create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Integer getCount() {
            return this.count;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        public static final class Builder {
            private Integer count; 
            private String label; 

            private Builder() {
            } 

            private Builder(GreenEnhancedResultCounterList model) {
                this.count = model.count;
                this.label = model.label;
            } 

            /**
             * <p>The number of video frames for the corresponding tag.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The category of the moderation result.</p>
             * 
             * <strong>example:</strong>
             * <p>porn</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            public GreenEnhancedResultCounterList build() {
                return new GreenEnhancedResultCounterList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class GreenEnhancedResultTopList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("Score")
        private String score;

        @com.aliyun.core.annotation.NameInMap("Timestamp")
        private String timestamp;

        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        private GreenEnhancedResultTopList(Builder builder) {
            this.label = builder.label;
            this.score = builder.score;
            this.timestamp = builder.timestamp;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GreenEnhancedResultTopList create() {
            return builder().build();
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return score
         */
        public String getScore() {
            return this.score;
        }

        /**
         * @return timestamp
         */
        public String getTimestamp() {
            return this.timestamp;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String label; 
            private String score; 
            private String timestamp; 
            private String url; 

            private Builder() {
            } 

            private Builder(GreenEnhancedResultTopList model) {
                this.label = model.label;
                this.score = model.score;
                this.timestamp = model.timestamp;
                this.url = model.url;
            } 

            /**
             * <p>The category of the moderation result.</p>
             * 
             * <strong>example:</strong>
             * <p>porn</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The confidence score of the video snapshot that hit the label.</p>
             * 
             * <strong>example:</strong>
             * <p>99.5</p>
             */
            public Builder score(String score) {
                this.score = score;
                return this;
            }

            /**
             * <p>The position of the video snapshot in the video.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-02T03:04:05Z</p>
             */
            public Builder timestamp(String timestamp) {
                this.timestamp = timestamp;
                return this;
            }

            /**
             * <p>The URL of the video snapshot.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/audit/snapshot-00001.jpg">https://example.com/audit/snapshot-00001.jpg</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public GreenEnhancedResultTopList build() {
                return new GreenEnhancedResultTopList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class GreenEnhancedResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AverageScore")
        private String averageScore;

        @com.aliyun.core.annotation.NameInMap("CounterList")
        private java.util.List<GreenEnhancedResultCounterList> counterList;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("MaxScore")
        private String maxScore;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        @com.aliyun.core.annotation.NameInMap("TopList")
        private java.util.List<GreenEnhancedResultTopList> topList;

        private GreenEnhancedResult(Builder builder) {
            this.averageScore = builder.averageScore;
            this.counterList = builder.counterList;
            this.label = builder.label;
            this.maxScore = builder.maxScore;
            this.suggestion = builder.suggestion;
            this.topList = builder.topList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GreenEnhancedResult create() {
            return builder().build();
        }

        /**
         * @return averageScore
         */
        public String getAverageScore() {
            return this.averageScore;
        }

        /**
         * @return counterList
         */
        public java.util.List<GreenEnhancedResultCounterList> getCounterList() {
            return this.counterList;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return maxScore
         */
        public String getMaxScore() {
            return this.maxScore;
        }

        /**
         * @return suggestion
         */
        public String getSuggestion() {
            return this.suggestion;
        }

        /**
         * @return topList
         */
        public java.util.List<GreenEnhancedResultTopList> getTopList() {
            return this.topList;
        }

        public static final class Builder {
            private String averageScore; 
            private java.util.List<GreenEnhancedResultCounterList> counterList; 
            private String label; 
            private String maxScore; 
            private String suggestion; 
            private java.util.List<GreenEnhancedResultTopList> topList; 

            private Builder() {
            } 

            private Builder(GreenEnhancedResult model) {
                this.averageScore = model.averageScore;
                this.counterList = model.counterList;
                this.label = model.label;
                this.maxScore = model.maxScore;
                this.suggestion = model.suggestion;
                this.topList = model.topList;
            } 

            /**
             * <p>The average confidence score of the hit frames. This parameter is not returned if no frames are hit.</p>
             * 
             * <strong>example:</strong>
             * <p>99.5</p>
             */
            public Builder averageScore(String averageScore) {
                this.averageScore = averageScore;
                return this;
            }

            /**
             * <p>The aggregation of violation tag counts, including Label for the Green tag and Count for the number of hit frames for the tag.</p>
             */
            public Builder counterList(java.util.List<GreenEnhancedResultCounterList> counterList) {
                this.counterList = counterList;
                return this;
            }

            /**
             * <p>The union of the hit native Green tags, which are concatenated by commas, such as pornographic_adultContent_tii. If no tags are hit, the value is normal.</p>
             * 
             * <strong>example:</strong>
             * <p>normal</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The highest confidence score of the hit frames. This parameter is not returned if no frames are hit.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder maxScore(String maxScore) {
                this.maxScore = maxScore;
                return this;
            }

            /**
             * <p>The image moderation conclusion, which is mapped from frameResult.riskLevel: high to block, medium or low to review, and none to pass.</p>
             * 
             * <strong>example:</strong>
             * <p>pass</p>
             */
            public Builder suggestion(String suggestion) {
                this.suggestion = suggestion;
                return this;
            }

            /**
             * <p>The details of the hit frames, sorted by confidence score in descending order.</p>
             */
            public Builder topList(java.util.List<GreenEnhancedResultTopList> topList) {
                this.topList = topList;
                return this;
            }

            public GreenEnhancedResult build() {
                return new GreenEnhancedResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class LiveResultCounterList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Integer count;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        private LiveResultCounterList(Builder builder) {
            this.count = builder.count;
            this.label = builder.label;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LiveResultCounterList create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Integer getCount() {
            return this.count;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        public static final class Builder {
            private Integer count; 
            private String label; 

            private Builder() {
            } 

            private Builder(LiveResultCounterList model) {
                this.count = model.count;
                this.label = model.label;
            } 

            /**
             * <p>The number of video snapshots.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The category of the moderation result. Valid values:</p>
             * <ul>
             * <li><strong>normal</strong>: normal</li>
             * <li><strong>meaningless</strong>: no content in the image, such as a black or white screen</li>
             * <li><strong>PIP</strong>: Picture-in-Picture (PiP)</li>
             * <li><strong>smoking</strong>: smoking</li>
             * <li><strong>drivelive</strong>: in-car live streaming</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>smoking</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            public LiveResultCounterList build() {
                return new LiveResultCounterList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class LiveResultTopList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("Score")
        private String score;

        @com.aliyun.core.annotation.NameInMap("Timestamp")
        private String timestamp;

        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        private LiveResultTopList(Builder builder) {
            this.label = builder.label;
            this.score = builder.score;
            this.timestamp = builder.timestamp;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LiveResultTopList create() {
            return builder().build();
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return score
         */
        public String getScore() {
            return this.score;
        }

        /**
         * @return timestamp
         */
        public String getTimestamp() {
            return this.timestamp;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String label; 
            private String score; 
            private String timestamp; 
            private String url; 

            private Builder() {
            } 

            private Builder(LiveResultTopList model) {
                this.label = model.label;
                this.score = model.score;
                this.timestamp = model.timestamp;
                this.url = model.url;
            } 

            /**
             * <p>The category of the moderation result. Valid values:</p>
             * <ul>
             * <li><strong>normal</strong>: normal</li>
             * <li><strong>meaningless</strong>: no content in the image, such as a black or white screen</li>
             * <li><strong>PIP</strong>: Picture-in-Picture (PiP)</li>
             * <li><strong>smoking</strong>: smoking</li>
             * <li><strong>drivelive</strong>: in-car live streaming</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>smoking</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The score of the video snapshot that hits the label.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder score(String score) {
                this.score = score;
                return this;
            }

            /**
             * <p>The position of the video snapshot in the video. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>500</p>
             */
            public Builder timestamp(String timestamp) {
                this.timestamp = timestamp;
                return this;
            }

            /**
             * <p>The URL of the video snapshot.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://temp-testbucket.oss-cn-shanghai.aliyuncs.com/aivideocensor/****.jpg">http://temp-testbucket.oss-cn-shanghai.aliyuncs.com/aivideocensor/****.jpg</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public LiveResultTopList build() {
                return new LiveResultTopList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class LiveResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AverageScore")
        private String averageScore;

        @com.aliyun.core.annotation.NameInMap("CounterList")
        private java.util.List<LiveResultCounterList> counterList;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("MaxScore")
        private String maxScore;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        @com.aliyun.core.annotation.NameInMap("TopList")
        private java.util.List<LiveResultTopList> topList;

        private LiveResult(Builder builder) {
            this.averageScore = builder.averageScore;
            this.counterList = builder.counterList;
            this.label = builder.label;
            this.maxScore = builder.maxScore;
            this.suggestion = builder.suggestion;
            this.topList = builder.topList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LiveResult create() {
            return builder().build();
        }

        /**
         * @return averageScore
         */
        public String getAverageScore() {
            return this.averageScore;
        }

        /**
         * @return counterList
         */
        public java.util.List<LiveResultCounterList> getCounterList() {
            return this.counterList;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return maxScore
         */
        public String getMaxScore() {
            return this.maxScore;
        }

        /**
         * @return suggestion
         */
        public String getSuggestion() {
            return this.suggestion;
        }

        /**
         * @return topList
         */
        public java.util.List<LiveResultTopList> getTopList() {
            return this.topList;
        }

        public static final class Builder {
            private String averageScore; 
            private java.util.List<LiveResultCounterList> counterList; 
            private String label; 
            private String maxScore; 
            private String suggestion; 
            private java.util.List<LiveResultTopList> topList; 

            private Builder() {
            } 

            private Builder(LiveResult model) {
                this.averageScore = model.averageScore;
                this.counterList = model.counterList;
                this.label = model.label;
                this.maxScore = model.maxScore;
                this.suggestion = model.suggestion;
                this.topList = model.topList;
            } 

            /**
             * <p>The average score of the moderation result.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder averageScore(String averageScore) {
                this.averageScore = averageScore;
                return this;
            }

            /**
             * <p>The categories of the moderation result and the number of video snapshots for each category.</p>
             */
            public Builder counterList(java.util.List<LiveResultCounterList> counterList) {
                this.counterList = counterList;
                return this;
            }

            /**
             * <p>The category of the moderation result. Valid values:</p>
             * <ul>
             * <li><strong>normal</strong>: normal</li>
             * <li><strong>meaningless</strong>: no content in the image, such as a black or white screen</li>
             * <li><strong>PIP</strong>: Picture-in-Picture (PiP)</li>
             * <li><strong>smoking</strong>: smoking</li>
             * <li><strong>drivelive</strong>: in-car live streaming</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>smoking</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The highest review score.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder maxScore(String maxScore) {
                this.maxScore = maxScore;
                return this;
            }

            /**
             * <p>The suggestion for the moderation result. Valid values:</p>
             * <ul>
             * <li><strong>block</strong>: The content violates regulations.</li>
             * <li><strong>review</strong>: The content is suspected of a violation.</li>
             * <li><strong>pass</strong>: The content passed the moderation.</li>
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
             * <p>The information about the video snapshots with the highest scores under the hit label.</p>
             */
            public Builder topList(java.util.List<LiveResultTopList> topList) {
                this.topList = topList;
                return this;
            }

            public LiveResult build() {
                return new LiveResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class LogoResultCounterList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Integer count;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        private LogoResultCounterList(Builder builder) {
            this.count = builder.count;
            this.label = builder.label;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LogoResultCounterList create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Integer getCount() {
            return this.count;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        public static final class Builder {
            private Integer count; 
            private String label; 

            private Builder() {
            } 

            private Builder(LogoResultCounterList model) {
                this.count = model.count;
                this.label = model.label;
            } 

            /**
             * <p>The number of video snapshots.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The category of the logo moderation result. Valid values:</p>
             * <ul>
             * <li><strong>normal</strong>: normal</li>
             * <li><strong>TV</strong>: contains a regulated logo</li>
             * <li><strong>trademark</strong>: contains a trademark</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>TV</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            public LogoResultCounterList build() {
                return new LogoResultCounterList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class LogoResultTopList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("Score")
        private String score;

        @com.aliyun.core.annotation.NameInMap("Timestamp")
        private String timestamp;

        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        private LogoResultTopList(Builder builder) {
            this.label = builder.label;
            this.score = builder.score;
            this.timestamp = builder.timestamp;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LogoResultTopList create() {
            return builder().build();
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return score
         */
        public String getScore() {
            return this.score;
        }

        /**
         * @return timestamp
         */
        public String getTimestamp() {
            return this.timestamp;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String label; 
            private String score; 
            private String timestamp; 
            private String url; 

            private Builder() {
            } 

            private Builder(LogoResultTopList model) {
                this.label = model.label;
                this.score = model.score;
                this.timestamp = model.timestamp;
                this.url = model.url;
            } 

            /**
             * <p>The category of the logo moderation result. Valid values:</p>
             * <ul>
             * <li><strong>normal</strong>: normal</li>
             * <li><strong>TV</strong>: contains a regulated logo</li>
             * <li><strong>trademark</strong>: contains a trademark</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>TV</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The score of the video snapshot that hits the label.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder score(String score) {
                this.score = score;
                return this;
            }

            /**
             * <p>The position of the video snapshot in the video. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>5000</p>
             */
            public Builder timestamp(String timestamp) {
                this.timestamp = timestamp;
                return this;
            }

            /**
             * <p>The URL of the video snapshot.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://temp-testbucket.oss-cn-shanghai.aliyuncs.com/aivideocensor/****.jpg">http://temp-testbucket.oss-cn-shanghai.aliyuncs.com/aivideocensor/****.jpg</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public LogoResultTopList build() {
                return new LogoResultTopList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class LogoResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AverageScore")
        private String averageScore;

        @com.aliyun.core.annotation.NameInMap("CounterList")
        private java.util.List<LogoResultCounterList> counterList;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("MaxScore")
        private String maxScore;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        @com.aliyun.core.annotation.NameInMap("TopList")
        private java.util.List<LogoResultTopList> topList;

        private LogoResult(Builder builder) {
            this.averageScore = builder.averageScore;
            this.counterList = builder.counterList;
            this.label = builder.label;
            this.maxScore = builder.maxScore;
            this.suggestion = builder.suggestion;
            this.topList = builder.topList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LogoResult create() {
            return builder().build();
        }

        /**
         * @return averageScore
         */
        public String getAverageScore() {
            return this.averageScore;
        }

        /**
         * @return counterList
         */
        public java.util.List<LogoResultCounterList> getCounterList() {
            return this.counterList;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return maxScore
         */
        public String getMaxScore() {
            return this.maxScore;
        }

        /**
         * @return suggestion
         */
        public String getSuggestion() {
            return this.suggestion;
        }

        /**
         * @return topList
         */
        public java.util.List<LogoResultTopList> getTopList() {
            return this.topList;
        }

        public static final class Builder {
            private String averageScore; 
            private java.util.List<LogoResultCounterList> counterList; 
            private String label; 
            private String maxScore; 
            private String suggestion; 
            private java.util.List<LogoResultTopList> topList; 

            private Builder() {
            } 

            private Builder(LogoResult model) {
                this.averageScore = model.averageScore;
                this.counterList = model.counterList;
                this.label = model.label;
                this.maxScore = model.maxScore;
                this.suggestion = model.suggestion;
                this.topList = model.topList;
            } 

            /**
             * <p>The average score of the video snapshots that hit the label.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder averageScore(String averageScore) {
                this.averageScore = averageScore;
                return this;
            }

            /**
             * <p>The categories of the moderation result and the number of video snapshots for each category.</p>
             */
            public Builder counterList(java.util.List<LogoResultCounterList> counterList) {
                this.counterList = counterList;
                return this;
            }

            /**
             * <p>The category of the logo moderation result. Valid values:</p>
             * <ul>
             * <li><strong>normal</strong>: normal</li>
             * <li><strong>TV</strong>: contains a regulated logo</li>
             * <li><strong>trademark</strong>: contains a trademark</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>TV</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The highest score of the video snapshots that hit the label.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder maxScore(String maxScore) {
                this.maxScore = maxScore;
                return this;
            }

            /**
             * <p>The suggestion for the logo moderation. Valid values:</p>
             * <ul>
             * <li><strong>block</strong>: The content violates regulations.</li>
             * <li><strong>review</strong>: The content is suspected of a violation.</li>
             * <li><strong>pass</strong>: The content passed the moderation.</li>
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
             * <p>The information about the video snapshots with the highest scores under the hit label.</p>
             */
            public Builder topList(java.util.List<LogoResultTopList> topList) {
                this.topList = topList;
                return this;
            }

            public LogoResult build() {
                return new LogoResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class PornResultCounterList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Integer count;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        private PornResultCounterList(Builder builder) {
            this.count = builder.count;
            this.label = builder.label;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PornResultCounterList create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Integer getCount() {
            return this.count;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        public static final class Builder {
            private Integer count; 
            private String label; 

            private Builder() {
            } 

            private Builder(PornResultCounterList model) {
                this.count = model.count;
                this.label = model.label;
            } 

            /**
             * <p>The number of video snapshots.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The pornography detection review result. Valid values:</p>
             * <ul>
             * <li><strong>porn</strong>: Pornographic.</li>
             * <li><strong>sexy</strong>: Sexy.</li>
             * <li><strong>normal</strong>: Normal.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>porn</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            public PornResultCounterList build() {
                return new PornResultCounterList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class PornResultTopList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("Score")
        private String score;

        @com.aliyun.core.annotation.NameInMap("Timestamp")
        private String timestamp;

        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        private PornResultTopList(Builder builder) {
            this.label = builder.label;
            this.score = builder.score;
            this.timestamp = builder.timestamp;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PornResultTopList create() {
            return builder().build();
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return score
         */
        public String getScore() {
            return this.score;
        }

        /**
         * @return timestamp
         */
        public String getTimestamp() {
            return this.timestamp;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String label; 
            private String score; 
            private String timestamp; 
            private String url; 

            private Builder() {
            } 

            private Builder(PornResultTopList model) {
                this.label = model.label;
                this.score = model.score;
                this.timestamp = model.timestamp;
                this.url = model.url;
            } 

            /**
             * <p>The pornography detection review result. Valid values:</p>
             * <ul>
             * <li><strong>porn</strong>: Pornographic.</li>
             * <li><strong>sexy</strong>: Sexy.</li>
             * <li><strong>normal</strong>: Normal.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>porn</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The score of the video snapshot that hits the label. Valid values: <code>[0, 100]</code>. The precision is 10 decimal places. The score indicates the probability that the snapshot belongs to the corresponding label category. A higher score indicates higher accuracy.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder score(String score) {
                this.score = score;
                return this;
            }

            /**
             * <p>The position of the video snapshot in the video. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>3005</p>
             */
            public Builder timestamp(String timestamp) {
                this.timestamp = timestamp;
                return this;
            }

            /**
             * <p>The URL of the video snapshot.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://temp-testbucket.oss-cn-shanghai.aliyuncs.com/aivideocensor/****.jpg">http://temp-testbucket.oss-cn-shanghai.aliyuncs.com/aivideocensor/****.jpg</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public PornResultTopList build() {
                return new PornResultTopList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class PornResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AverageScore")
        private String averageScore;

        @com.aliyun.core.annotation.NameInMap("CounterList")
        private java.util.List<PornResultCounterList> counterList;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("MaxScore")
        private String maxScore;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        @com.aliyun.core.annotation.NameInMap("TopList")
        private java.util.List<PornResultTopList> topList;

        private PornResult(Builder builder) {
            this.averageScore = builder.averageScore;
            this.counterList = builder.counterList;
            this.label = builder.label;
            this.maxScore = builder.maxScore;
            this.suggestion = builder.suggestion;
            this.topList = builder.topList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PornResult create() {
            return builder().build();
        }

        /**
         * @return averageScore
         */
        public String getAverageScore() {
            return this.averageScore;
        }

        /**
         * @return counterList
         */
        public java.util.List<PornResultCounterList> getCounterList() {
            return this.counterList;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return maxScore
         */
        public String getMaxScore() {
            return this.maxScore;
        }

        /**
         * @return suggestion
         */
        public String getSuggestion() {
            return this.suggestion;
        }

        /**
         * @return topList
         */
        public java.util.List<PornResultTopList> getTopList() {
            return this.topList;
        }

        public static final class Builder {
            private String averageScore; 
            private java.util.List<PornResultCounterList> counterList; 
            private String label; 
            private String maxScore; 
            private String suggestion; 
            private java.util.List<PornResultTopList> topList; 

            private Builder() {
            } 

            private Builder(PornResult model) {
                this.averageScore = model.averageScore;
                this.counterList = model.counterList;
                this.label = model.label;
                this.maxScore = model.maxScore;
                this.suggestion = model.suggestion;
                this.topList = model.topList;
            } 

            /**
             * <p>The average score of the video snapshots that hit the label. Valid values: <code>[0, 100]</code>. The precision is 10 decimal places. The score indicates the probability that the snapshot belongs to the corresponding label category. A higher score indicates higher accuracy.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder averageScore(String averageScore) {
                this.averageScore = averageScore;
                return this;
            }

            /**
             * <p>The categories of the review results and the number of video snapshots for each category.</p>
             */
            public Builder counterList(java.util.List<PornResultCounterList> counterList) {
                this.counterList = counterList;
                return this;
            }

            /**
             * <p>The pornography detection review result. Valid values:</p>
             * <ul>
             * <li><strong>porn</strong>: Pornographic.</li>
             * <li><strong>sexy</strong>: Sexy.</li>
             * <li><strong>normal</strong>: Normal.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>porn</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The highest score of the video snapshots that hit the label. Valid values: <code>[0, 100]</code>. The precision is 10 decimal places. The score indicates the probability that the snapshot belongs to the corresponding label category. A higher score indicates higher accuracy.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder maxScore(String maxScore) {
                this.maxScore = maxScore;
                return this;
            }

            /**
             * <p>The pornography detection review suggestion. Valid values:</p>
             * <ul>
             * <li><strong>block</strong>: Violation.</li>
             * <li><strong>review</strong>: Suspected.</li>
             * <li><strong>pass</strong>: Passed.</li>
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
             * <p>The information about the video snapshots with the highest scores under the hit label.</p>
             */
            public Builder topList(java.util.List<PornResultTopList> topList) {
                this.topList = topList;
                return this;
            }

            public PornResult build() {
                return new PornResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class TerrorismResultCounterList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Integer count;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        private TerrorismResultCounterList(Builder builder) {
            this.count = builder.count;
            this.label = builder.label;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TerrorismResultCounterList create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Integer getCount() {
            return this.count;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        public static final class Builder {
            private Integer count; 
            private String label; 

            private Builder() {
            } 

            private Builder(TerrorismResultCounterList model) {
                this.count = model.count;
                this.label = model.label;
            } 

            /**
             * <p>The number of video snapshots.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The terrorist and political content review result. Valid values:</p>
             * <ul>
             * <li><strong>normal</strong>: Normal.</li>
             * <li><strong>bloody</strong>: Bloody.</li>
             * <li><strong>explosion</strong>: Explosion and smoke.</li>
             * <li><strong>outfit</strong>: Special outfit.</li>
             * <li><strong>logo</strong>: Special logo.</li>
             * <li><strong>weapon</strong>: Weapon.</li>
             * <li><strong>politics</strong>: Political content.</li>
             * <li><strong>violence</strong>: Violence.</li>
             * <li><strong>crowd</strong>: Crowd gathering.</li>
             * <li><strong>parade</strong>: Parade.</li>
             * <li><strong>carcrash</strong>: Car crash scene.</li>
             * <li><strong>flag</strong>: Flag.</li>
             * <li><strong>location</strong>: Landmark.</li>
             * <li><strong>others</strong>: Others.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>terrorism</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            public TerrorismResultCounterList build() {
                return new TerrorismResultCounterList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class TerrorismResultTopList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("Score")
        private String score;

        @com.aliyun.core.annotation.NameInMap("Timestamp")
        private String timestamp;

        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        private TerrorismResultTopList(Builder builder) {
            this.label = builder.label;
            this.score = builder.score;
            this.timestamp = builder.timestamp;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TerrorismResultTopList create() {
            return builder().build();
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return score
         */
        public String getScore() {
            return this.score;
        }

        /**
         * @return timestamp
         */
        public String getTimestamp() {
            return this.timestamp;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String label; 
            private String score; 
            private String timestamp; 
            private String url; 

            private Builder() {
            } 

            private Builder(TerrorismResultTopList model) {
                this.label = model.label;
                this.score = model.score;
                this.timestamp = model.timestamp;
                this.url = model.url;
            } 

            /**
             * <p>The terrorist and political content review result. Valid values:</p>
             * <ul>
             * <li><strong>normal</strong>: Normal.</li>
             * <li><strong>bloody</strong>: Bloody.</li>
             * <li><strong>explosion</strong>: Explosion and smoke.</li>
             * <li><strong>outfit</strong>: Special outfit.</li>
             * <li><strong>logo</strong>: Special logo.</li>
             * <li><strong>weapon</strong>: Weapon.</li>
             * <li><strong>politics</strong>: Political content.</li>
             * <li><strong>violence</strong>: Violence.</li>
             * <li><strong>crowd</strong>: Crowd gathering.</li>
             * <li><strong>parade</strong>: Parade.</li>
             * <li><strong>carcrash</strong>: Car crash scene.</li>
             * <li><strong>flag</strong>: Flag.</li>
             * <li><strong>location</strong>: Landmark.</li>
             * <li><strong>others</strong>: Others.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>normal</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The score of the video snapshot that hits the label. Valid values: <code>[0, 100]</code>. The precision is 10 decimal places. The score indicates the probability that the snapshot belongs to the corresponding label category. A higher score indicates higher accuracy.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder score(String score) {
                this.score = score;
                return this;
            }

            /**
             * <p>The position of the video snapshot in the video. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder timestamp(String timestamp) {
                this.timestamp = timestamp;
                return this;
            }

            /**
             * <p>The URL of the video snapshot.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://ali*****.com/aivideocensor/yytysursrutyrxuq/****.jpg">http://ali*****.com/aivideocensor/yytysursrutyrxuq/****.jpg</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public TerrorismResultTopList build() {
                return new TerrorismResultTopList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class TerrorismResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AverageScore")
        private String averageScore;

        @com.aliyun.core.annotation.NameInMap("CounterList")
        private java.util.List<TerrorismResultCounterList> counterList;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("MaxScore")
        private String maxScore;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        @com.aliyun.core.annotation.NameInMap("TopList")
        private java.util.List<TerrorismResultTopList> topList;

        private TerrorismResult(Builder builder) {
            this.averageScore = builder.averageScore;
            this.counterList = builder.counterList;
            this.label = builder.label;
            this.maxScore = builder.maxScore;
            this.suggestion = builder.suggestion;
            this.topList = builder.topList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TerrorismResult create() {
            return builder().build();
        }

        /**
         * @return averageScore
         */
        public String getAverageScore() {
            return this.averageScore;
        }

        /**
         * @return counterList
         */
        public java.util.List<TerrorismResultCounterList> getCounterList() {
            return this.counterList;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return maxScore
         */
        public String getMaxScore() {
            return this.maxScore;
        }

        /**
         * @return suggestion
         */
        public String getSuggestion() {
            return this.suggestion;
        }

        /**
         * @return topList
         */
        public java.util.List<TerrorismResultTopList> getTopList() {
            return this.topList;
        }

        public static final class Builder {
            private String averageScore; 
            private java.util.List<TerrorismResultCounterList> counterList; 
            private String label; 
            private String maxScore; 
            private String suggestion; 
            private java.util.List<TerrorismResultTopList> topList; 

            private Builder() {
            } 

            private Builder(TerrorismResult model) {
                this.averageScore = model.averageScore;
                this.counterList = model.counterList;
                this.label = model.label;
                this.maxScore = model.maxScore;
                this.suggestion = model.suggestion;
                this.topList = model.topList;
            } 

            /**
             * <p>The average score of the video snapshots that hit the label. Valid values: <code>[0, 100]</code>. The precision is 10 decimal places. The score indicates the probability that the snapshot belongs to the corresponding label category. A higher score indicates higher accuracy.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder averageScore(String averageScore) {
                this.averageScore = averageScore;
                return this;
            }

            /**
             * <p>The categories of the terrorist and political content review results and the number of video snapshots for each category.</p>
             */
            public Builder counterList(java.util.List<TerrorismResultCounterList> counterList) {
                this.counterList = counterList;
                return this;
            }

            /**
             * <p>The terrorist and political content review result. Valid values:</p>
             * <ul>
             * <li><strong>normal</strong>: Normal.</li>
             * <li><strong>bloody</strong>: Bloody.</li>
             * <li><strong>explosion</strong>: Explosion and smoke.</li>
             * <li><strong>outfit</strong>: Special outfit.</li>
             * <li><strong>logo</strong>: Special logo.</li>
             * <li><strong>weapon</strong>: Weapon.</li>
             * <li><strong>politics</strong>: Political content.</li>
             * <li><strong>violence</strong>: Violence.</li>
             * <li><strong>crowd</strong>: Crowd gathering.</li>
             * <li><strong>parade</strong>: Parade.</li>
             * <li><strong>carcrash</strong>: Car crash scene.</li>
             * <li><strong>flag</strong>: Flag.</li>
             * <li><strong>location</strong>: Landmark.</li>
             * <li><strong>others</strong>: Others.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>normal</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The highest score of the video snapshots that hit the label. Valid values: <code>[0, 100]</code>. The precision is 10 decimal places. The score indicates the probability that the snapshot belongs to the corresponding label category. A higher score indicates higher accuracy.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder maxScore(String maxScore) {
                this.maxScore = maxScore;
                return this;
            }

            /**
             * <p>The terrorist and political content review suggestion. Valid values:</p>
             * <ul>
             * <li><strong>block</strong>: Violation.</li>
             * <li><strong>review</strong>: Suspected.</li>
             * <li><strong>pass</strong>: Passed.</li>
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
             * <p>The information about the video snapshots with the highest scores under the hit label.</p>
             */
            public Builder topList(java.util.List<TerrorismResultTopList> topList) {
                this.topList = topList;
                return this;
            }

            public TerrorismResult build() {
                return new TerrorismResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class VideoResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AdResult")
        private AdResult adResult;

        @com.aliyun.core.annotation.NameInMap("GreenEnhancedResult")
        private GreenEnhancedResult greenEnhancedResult;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("LiveResult")
        private LiveResult liveResult;

        @com.aliyun.core.annotation.NameInMap("LogoResult")
        private LogoResult logoResult;

        @com.aliyun.core.annotation.NameInMap("PornResult")
        private PornResult pornResult;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        @com.aliyun.core.annotation.NameInMap("TerrorismResult")
        private TerrorismResult terrorismResult;

        private VideoResult(Builder builder) {
            this.adResult = builder.adResult;
            this.greenEnhancedResult = builder.greenEnhancedResult;
            this.label = builder.label;
            this.liveResult = builder.liveResult;
            this.logoResult = builder.logoResult;
            this.pornResult = builder.pornResult;
            this.suggestion = builder.suggestion;
            this.terrorismResult = builder.terrorismResult;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VideoResult create() {
            return builder().build();
        }

        /**
         * @return adResult
         */
        public AdResult getAdResult() {
            return this.adResult;
        }

        /**
         * @return greenEnhancedResult
         */
        public GreenEnhancedResult getGreenEnhancedResult() {
            return this.greenEnhancedResult;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return liveResult
         */
        public LiveResult getLiveResult() {
            return this.liveResult;
        }

        /**
         * @return logoResult
         */
        public LogoResult getLogoResult() {
            return this.logoResult;
        }

        /**
         * @return pornResult
         */
        public PornResult getPornResult() {
            return this.pornResult;
        }

        /**
         * @return suggestion
         */
        public String getSuggestion() {
            return this.suggestion;
        }

        /**
         * @return terrorismResult
         */
        public TerrorismResult getTerrorismResult() {
            return this.terrorismResult;
        }

        public static final class Builder {
            private AdResult adResult; 
            private GreenEnhancedResult greenEnhancedResult; 
            private String label; 
            private LiveResult liveResult; 
            private LogoResult logoResult; 
            private PornResult pornResult; 
            private String suggestion; 
            private TerrorismResult terrorismResult; 

            private Builder() {
            } 

            private Builder(VideoResult model) {
                this.adResult = model.adResult;
                this.greenEnhancedResult = model.greenEnhancedResult;
                this.label = model.label;
                this.liveResult = model.liveResult;
                this.logoResult = model.logoResult;
                this.pornResult = model.pornResult;
                this.suggestion = model.suggestion;
                this.terrorismResult = model.terrorismResult;
            } 

            /**
             * <p>The ad review result.</p>
             */
            public Builder adResult(AdResult adResult) {
                this.adResult = adResult;
                return this;
            }

            /**
             * <p>The moderation result of the GreenEnhanced route.</p>
             */
            public Builder greenEnhancedResult(GreenEnhancedResult greenEnhancedResult) {
                this.greenEnhancedResult = greenEnhancedResult;
                return this;
            }

            /**
             * <p>The review result category. Valid values:</p>
             * <ul>
             * <li><strong>porn</strong>: Pornographic content.</li>
             * <li><strong>terrorism</strong>: Terrorist and political content.</li>
             * <li><strong>ad</strong>: Image and text violation.</li>
             * <li><strong>live</strong>: Undesirable scene.</li>
             * <li><strong>logo</strong>: Image logo.</li>
             * <li><strong>normal</strong>: Normal.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>normal</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The harmful content moderation result.</p>
             */
            public Builder liveResult(LiveResult liveResult) {
                this.liveResult = liveResult;
                return this;
            }

            /**
             * <p>The logo moderation result.</p>
             */
            public Builder logoResult(LogoResult logoResult) {
                this.logoResult = logoResult;
                return this;
            }

            /**
             * <p>The pornography detection review result.</p>
             */
            public Builder pornResult(PornResult pornResult) {
                this.pornResult = pornResult;
                return this;
            }

            /**
             * <p>The video review result suggestion. Valid values:</p>
             * <ul>
             * <li><strong>block</strong>: Violation.</li>
             * <li><strong>review</strong>: Suspected.</li>
             * <li><strong>pass</strong>: Passed.</li>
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
             * <p>The terrorist and political content review result.</p>
             */
            public Builder terrorismResult(TerrorismResult terrorismResult) {
                this.terrorismResult = terrorismResult;
                return this;
            }

            public VideoResult build() {
                return new VideoResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AbnormalModules")
        private String abnormalModules;

        @com.aliyun.core.annotation.NameInMap("AudioResult")
        private java.util.List<AudioResult> audioResult;

        @com.aliyun.core.annotation.NameInMap("ImageResult")
        private java.util.List<ImageResult> imageResult;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        @com.aliyun.core.annotation.NameInMap("TextResult")
        private java.util.List<TextResult> textResult;

        @com.aliyun.core.annotation.NameInMap("VideoResult")
        private VideoResult videoResult;

        private Data(Builder builder) {
            this.abnormalModules = builder.abnormalModules;
            this.audioResult = builder.audioResult;
            this.imageResult = builder.imageResult;
            this.label = builder.label;
            this.suggestion = builder.suggestion;
            this.textResult = builder.textResult;
            this.videoResult = builder.videoResult;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return abnormalModules
         */
        public String getAbnormalModules() {
            return this.abnormalModules;
        }

        /**
         * @return audioResult
         */
        public java.util.List<AudioResult> getAudioResult() {
            return this.audioResult;
        }

        /**
         * @return imageResult
         */
        public java.util.List<ImageResult> getImageResult() {
            return this.imageResult;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return suggestion
         */
        public String getSuggestion() {
            return this.suggestion;
        }

        /**
         * @return textResult
         */
        public java.util.List<TextResult> getTextResult() {
            return this.textResult;
        }

        /**
         * @return videoResult
         */
        public VideoResult getVideoResult() {
            return this.videoResult;
        }

        public static final class Builder {
            private String abnormalModules; 
            private java.util.List<AudioResult> audioResult; 
            private java.util.List<ImageResult> imageResult; 
            private String label; 
            private String suggestion; 
            private java.util.List<TextResult> textResult; 
            private VideoResult videoResult; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.abnormalModules = model.abnormalModules;
                this.audioResult = model.audioResult;
                this.imageResult = model.imageResult;
                this.label = model.label;
                this.suggestion = model.suggestion;
                this.textResult = model.textResult;
                this.videoResult = model.videoResult;
            } 

            /**
             * <p>The reviewed content that contains violations. Multiple values are separated by commas (,). Valid values:</p>
             * <ul>
             * <li><strong>video</strong>: Video.</li>
             * <li><strong>image-cover</strong>: Thumbnail.</li>
             * <li><strong>text-title</strong>: Title.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>video</p>
             */
            public Builder abnormalModules(String abnormalModules) {
                this.abnormalModules = abnormalModules;
                return this;
            }

            /**
             * <p>The audio review result.</p>
             */
            public Builder audioResult(java.util.List<AudioResult> audioResult) {
                this.audioResult = audioResult;
                return this;
            }

            /**
             * <p>The image review result.</p>
             */
            public Builder imageResult(java.util.List<ImageResult> imageResult) {
                this.imageResult = imageResult;
                return this;
            }

            /**
             * <p>The review result category. Multiple values are separated by commas (,). Valid values:</p>
             * <ul>
             * <li><strong>porn</strong>: Pornographic content.</li>
             * <li><strong>terrorism</strong>: Terrorist and political content.</li>
             * <li><strong>ad</strong>: Image and text violation.</li>
             * <li><strong>live</strong>: Undesirable scene.</li>
             * <li><strong>logo</strong>: Image logo.</li>
             * <li><strong>audio</strong>: Audio anti-spam.</li>
             * <li><strong>normal</strong>: Normal.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>normal</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The review result suggestion. Valid values:</p>
             * <ul>
             * <li><strong>block</strong>: Violation.</li>
             * <li><strong>review</strong>: Suspected.</li>
             * <li><strong>pass</strong>: Passed.</li>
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
             * <p>The text review result.</p>
             */
            public Builder textResult(java.util.List<TextResult> textResult) {
                this.textResult = textResult;
                return this;
            }

            /**
             * <p>The video review result.</p>
             */
            public Builder videoResult(VideoResult videoResult) {
                this.videoResult = videoResult;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAIMediaAuditJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetAIMediaAuditJobResponseBody</p>
     */
    public static class MediaAuditJob extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("CompleteTime")
        private String completeTime;

        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("Data")
        private Data data;

        @com.aliyun.core.annotation.NameInMap("JobId")
        private String jobId;

        @com.aliyun.core.annotation.NameInMap("MediaId")
        private String mediaId;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private MediaAuditJob(Builder builder) {
            this.code = builder.code;
            this.completeTime = builder.completeTime;
            this.creationTime = builder.creationTime;
            this.data = builder.data;
            this.jobId = builder.jobId;
            this.mediaId = builder.mediaId;
            this.message = builder.message;
            this.status = builder.status;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MediaAuditJob create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return completeTime
         */
        public String getCompleteTime() {
            return this.completeTime;
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return data
         */
        public Data getData() {
            return this.data;
        }

        /**
         * @return jobId
         */
        public String getJobId() {
            return this.jobId;
        }

        /**
         * @return mediaId
         */
        public String getMediaId() {
            return this.mediaId;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String code; 
            private String completeTime; 
            private String creationTime; 
            private Data data; 
            private String jobId; 
            private String mediaId; 
            private String message; 
            private String status; 
            private String type; 

            private Builder() {
            } 

            private Builder(MediaAuditJob model) {
                this.code = model.code;
                this.completeTime = model.completeTime;
                this.creationTime = model.creationTime;
                this.data = model.data;
                this.jobId = model.jobId;
                this.mediaId = model.mediaId;
                this.message = model.message;
                this.status = model.status;
                this.type = model.type;
            } 

            /**
             * <p>The job error code. This field is applicable when the status is fail.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The end time of the job. Format: <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z (UTC).</p>
             * 
             * <strong>example:</strong>
             * <p>2017-01-11T13:00:00Z</p>
             */
            public Builder completeTime(String completeTime) {
                this.completeTime = completeTime;
                return this;
            }

            /**
             * <p>The start time of the job. Format: <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z (UTC).</p>
             * 
             * <strong>example:</strong>
             * <p>2017-01-11T12:00:00Z</p>
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The job result data.</p>
             */
            public Builder data(Data data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The job ID.</p>
             * 
             * <strong>example:</strong>
             * <p>bdbc266af6894*****943a70176d92e9</p>
             */
            public Builder jobId(String jobId) {
                this.jobId = jobId;
                return this;
            }

            /**
             * <p>The video ID.</p>
             * 
             * <strong>example:</strong>
             * <p>fe028d09441d*****d1afffb138cd7e</p>
             */
            public Builder mediaId(String mediaId) {
                this.mediaId = mediaId;
                return this;
            }

            /**
             * <p>The job error message. This field is applicable when the status is fail.</p>
             * 
             * <strong>example:</strong>
             * <p>OK</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The job status. Valid values:</p>
             * <ul>
             * <li><strong>success</strong>: Success.</li>
             * <li><strong>fail</strong>: Failure.</li>
             * <li><strong>init</strong>: Initialized.</li>
             * <li><strong>processing</strong>: Processing.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>success</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The job type. Currently, only automated review is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>AIMediaAudit</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public MediaAuditJob build() {
                return new MediaAuditJob(this);
            } 

        } 

    }
}
