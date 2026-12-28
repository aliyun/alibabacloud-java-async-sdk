// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ice20201109.models;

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
 * {@link ListCustomizedVoicesResponseBody} extends {@link TeaModel}
 *
 * <p>ListCustomizedVoicesResponseBody</p>
 */
public class ListCustomizedVoicesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ListCustomizedVoicesResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListCustomizedVoicesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListCustomizedVoicesResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The returned data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p><strong><strong><strong>11-DB8D-4A9A-875B-275798</strong></strong></strong></p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. Valid values:</p>
         * <ul>
         * <li>true: The request is successful.</li>
         * <li>false: The request fails.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ListCustomizedVoicesResponseBody build() {
            return new ListCustomizedVoicesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListCustomizedVoicesResponseBody} extends {@link TeaModel}
     *
     * <p>ListCustomizedVoicesResponseBody</p>
     */
    public static class CustomizedVoiceList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DemoAudioMediaId")
        private String demoAudioMediaId;

        @com.aliyun.core.annotation.NameInMap("Gender")
        private String gender;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private String modelId;

        @com.aliyun.core.annotation.NameInMap("Scenario")
        private String scenario;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("VoiceDesc")
        private String voiceDesc;

        @com.aliyun.core.annotation.NameInMap("VoiceId")
        private String voiceId;

        @com.aliyun.core.annotation.NameInMap("VoiceName")
        private String voiceName;

        private CustomizedVoiceList(Builder builder) {
            this.demoAudioMediaId = builder.demoAudioMediaId;
            this.gender = builder.gender;
            this.modelId = builder.modelId;
            this.scenario = builder.scenario;
            this.type = builder.type;
            this.voiceDesc = builder.voiceDesc;
            this.voiceId = builder.voiceId;
            this.voiceName = builder.voiceName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CustomizedVoiceList create() {
            return builder().build();
        }

        /**
         * @return demoAudioMediaId
         */
        public String getDemoAudioMediaId() {
            return this.demoAudioMediaId;
        }

        /**
         * @return gender
         */
        public String getGender() {
            return this.gender;
        }

        /**
         * @return modelId
         */
        public String getModelId() {
            return this.modelId;
        }

        /**
         * @return scenario
         */
        public String getScenario() {
            return this.scenario;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return voiceDesc
         */
        public String getVoiceDesc() {
            return this.voiceDesc;
        }

        /**
         * @return voiceId
         */
        public String getVoiceId() {
            return this.voiceId;
        }

        /**
         * @return voiceName
         */
        public String getVoiceName() {
            return this.voiceName;
        }

        public static final class Builder {
            private String demoAudioMediaId; 
            private String gender; 
            private String modelId; 
            private String scenario; 
            private String type; 
            private String voiceDesc; 
            private String voiceId; 
            private String voiceName; 

            private Builder() {
            } 

            private Builder(CustomizedVoiceList model) {
                this.demoAudioMediaId = model.demoAudioMediaId;
                this.gender = model.gender;
                this.modelId = model.modelId;
                this.scenario = model.scenario;
                this.type = model.type;
                this.voiceDesc = model.voiceDesc;
                this.voiceId = model.voiceId;
                this.voiceName = model.voiceName;
            } 

            /**
             * <p>The media asset ID of the demo audio.</p>
             * 
             * <strong>example:</strong>
             * <p><strong><strong>4d5e829d498aaf966b119348</strong></strong></p>
             */
            public Builder demoAudioMediaId(String demoAudioMediaId) {
                this.demoAudioMediaId = demoAudioMediaId;
                return this;
            }

            /**
             * <p>The gender. Valid values:</p>
             * <ul>
             * <li>female: Female.</li>
             * <li>male: Male.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>male</p>
             */
            public Builder gender(String gender) {
                this.gender = gender;
                return this;
            }

            /**
             * <p>The ID of the voice cloning model.</p>
             * 
             * <strong>example:</strong>
             * <p>cosyvoice-v3.5-flash</p>
             */
            public Builder modelId(String modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The scenario. Valid values:</p>
             * <ul>
             * <li>story: Story.</li>
             * <li>interaction: Interaction.</li>
             * <li>navigation: Navigation.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>story</p>
             */
            public Builder scenario(String scenario) {
                this.scenario = scenario;
                return this;
            }

            /**
             * <p>The voice type. Valid values:</p>
             * <ul>
             * <li>Basic: Basic Edition.</li>
             * <li>Standard: Standard Edition.</li>
             * <li>CosyVoice: CosyVoice Edition.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Standard</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The voice description.</p>
             * 
             * <strong>example:</strong>
             * <p>This is a personalized vocal small special</p>
             */
            public Builder voiceDesc(String voiceDesc) {
                this.voiceDesc = voiceDesc;
                return this;
            }

            /**
             * <p>The voice ID.</p>
             * 
             * <strong>example:</strong>
             * <p>xiaozhuan</p>
             */
            public Builder voiceId(String voiceId) {
                this.voiceId = voiceId;
                return this;
            }

            /**
             * <p>The voice name, which is typically in Chinese.</p>
             * 
             * <strong>example:</strong>
             * <p>The voice name.</p>
             */
            public Builder voiceName(String voiceName) {
                this.voiceName = voiceName;
                return this;
            }

            public CustomizedVoiceList build() {
                return new CustomizedVoiceList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListCustomizedVoicesResponseBody} extends {@link TeaModel}
     *
     * <p>ListCustomizedVoicesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CustomizedVoiceList")
        private java.util.List<CustomizedVoiceList> customizedVoiceList;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private Data(Builder builder) {
            this.customizedVoiceList = builder.customizedVoiceList;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return customizedVoiceList
         */
        public java.util.List<CustomizedVoiceList> getCustomizedVoiceList() {
            return this.customizedVoiceList;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<CustomizedVoiceList> customizedVoiceList; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.customizedVoiceList = model.customizedVoiceList;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The list of personalized voices.</p>
             */
            public Builder customizedVoiceList(java.util.List<CustomizedVoiceList> customizedVoiceList) {
                this.customizedVoiceList = customizedVoiceList;
                return this;
            }

            /**
             * <p>The total number of records.</p>
             * 
             * <strong>example:</strong>
             * <p>41</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
